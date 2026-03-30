package com.tripnest.service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.tripnest.entity.Attraction;
import com.tripnest.entity.Itinerary;
import com.tripnest.entity.ItineraryRequest;
import com.tripnest.repository.AttractionRepository;

@Service
public class ItineraryService {
    
    private final AttractionRepository attractionRepository;
    
    public ItineraryService(AttractionRepository attractionRepository) {
        this.attractionRepository = attractionRepository;
    }
    public Itinerary generateItinerary(ItineraryRequest request) {
    List<Attraction> attractions = attractionRepository.findByDestination(request.getDestination());
    
    if (attractions.isEmpty()) {
        throw new RuntimeException("No attractions found for " + request.getDestination());
    }
    
    // 🔥 FIXED FILTER - Much more flexible season matching
    List<Attraction> filteredAttractions = attractions.stream()
        .filter(attraction -> {
            if (request.getSeason() == null || request.getSeason().isEmpty()) return true;
            return attraction.getBestSeason().equals("All Year") || 
                   attraction.getBestSeason().contains(request.getSeason()) ||
                   request.getSeason().contains("All") ||
                   request.getSeason().equals("any");
        })
        .sorted((a1, a2) -> a2.getPopularity() - a1.getPopularity())
        .collect(Collectors.toList());
    
    // Use ALL filtered attractions - no artificial limit!
    int attractionsPerDay = getAttractionsPerDay(request.getDays());
    int totalAttractionsNeeded = Math.min(filteredAttractions.size(), request.getDays() * attractionsPerDay);
    
    List<Attraction> selectedAttractions = filteredAttractions.subList(0, totalAttractionsNeeded);
    
    List<String> dailyPlan = createDailyPlan(selectedAttractions, request.getDays(), attractionsPerDay);
    
    Itinerary itinerary = new Itinerary();
    itinerary.setDestination(request.getDestination());
    itinerary.setTotalDays(request.getDays());
    itinerary.setStartDate(LocalDate.now());
    itinerary.setDailyPlan(dailyPlan);
    
    return itinerary;
}


    
    // ✅ NEW: Smart attractions per day logic
    private int getAttractionsPerDay(int days) {
        return switch(days) {
            case 2, 3 -> 3;     // Short trips: 3/day (6-9 total)
            case 4, 5, 6, 7 -> 2;  // Longer trips: 2/day (8-14 total)
            default -> 2;
        };
    }
    
    // ✅ FIXED: Proper daily grouping
    private List<String> createDailyPlan(List<Attraction> attractions, int days, int attractionsPerDay) {
        List<String> dailyPlan = new ArrayList<>();
        
        for(int day = 1; day <= days; day++) {
            List<Attraction> dayAttractions = new ArrayList<>();
            
            // Get attractions for THIS DAY only
            int startIndex = (day - 1) * attractionsPerDay;
            int endIndex = Math.min(day * attractionsPerDay, attractions.size());
            
            for(int i = startIndex; i < endIndex; i++) {
                dayAttractions.add(attractions.get(i));
            }
            
            // Format day with ALL attractions
            if (!dayAttractions.isEmpty()) {
                String daySummary = String.format("Day %d: ", day);
                StringBuilder attractionsList = new StringBuilder();
                
                for(int j = 0; j < dayAttractions.size(); j++) {
                    Attraction attr = dayAttractions.get(j);
                    attractionsList.append("🏛️ ")
                                  .append(attr.getName())
                                  .append(" (")
                                  .append(attr.getDurationHours())
                                  .append("h)");
                    if (j < dayAttractions.size() - 1) {
                        attractionsList.append(" → ");
                    }
                }
                
                dailyPlan.add(daySummary + attractionsList.toString());
            }
        }
        
        return dailyPlan;
    }
    // 🔥 NEW: Time-based daily grouping (max 9h/day)
private List<String> createTimeBasedDailyPlan(List<Attraction> attractions, int totalDays) {
    List<String> dailyPlan = new ArrayList<>();
    List<Attraction> remainingAttractions = new ArrayList<>(attractions);
    
    for (int day = 1; day <= totalDays; day++) {
        List<Attraction> dayAttractions = new ArrayList<>();
        double totalDayHours = 0;
        
        // Fill day until 9 hours OR no attractions left
        Iterator<Attraction> iterator = remainingAttractions.iterator();
        while (iterator.hasNext() && totalDayHours < 9.0) {
            Attraction attr = iterator.next();
            if (totalDayHours + attr.getDurationHours() <= 9.0) {
                dayAttractions.add(attr);
                totalDayHours += attr.getDurationHours();
                iterator.remove();
            }
        }
        
        // Format day summary
        if (!dayAttractions.isEmpty()) {
            StringBuilder daySummary = new StringBuilder("Day " + day + " (" + String.format("%.1f", totalDayHours) + "h): ");
            for (int i = 0; i < dayAttractions.size(); i++) {
                Attraction a = dayAttractions.get(i);
                daySummary.append("🏯 ").append(a.getName()).append(" (")
                         .append(String.format("%.1f", a.getDurationHours())).append("h)");
                if (i < dayAttractions.size() - 1) {
                    daySummary.append(" → ");
                }
            }
            dailyPlan.add(daySummary.toString());
        } else if (day == 1) {
            dailyPlan.add("Day 1: Explore local markets and relax");
        }
        
        // Stop if no attractions left
        if (remainingAttractions.isEmpty()) break;
    }
    
    return dailyPlan;
}

}

package com.tripnest.controller;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.tripnest.entity.Itinerary;
import com.tripnest.entity.ItineraryRequest;
import com.tripnest.service.ItineraryService;

@RestController
@RequestMapping("/api/tripnest")
@CrossOrigin(origins = {"http://localhost:5500"})
public class TripNestController {
    
    private final ItineraryService itineraryService;
    
    public TripNestController(ItineraryService itineraryService) {
        this.itineraryService = itineraryService;
    }
    
    @PostMapping("/itinerary")
    public Itinerary generateItinerary(@RequestBody ItineraryRequest request) {
        return itineraryService.generateItinerary(request);
    }
    
    @GetMapping("/health")
    public String healthCheck() {
        return "{\"status\": \"TripNest Backend LIVE! 🚀\"}";
    }
}

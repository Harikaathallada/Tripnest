package com.tripnest;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.tripnest.entity.Attraction;
import com.tripnest.repository.AttractionRepository;

@Component
public class DataLoader implements CommandLineRunner {
    
    private final AttractionRepository repository;
    
    public DataLoader(AttractionRepository repository) {
        this.repository = repository;
    }
    
    private Attraction createAttraction(String name, String destination, String cluster, 
                                      double durationHours, String bestSeason, double travelTimeMin, 
                                      int popularity, String description) {
        Attraction attr = new Attraction();
        attr.setName(name);
        attr.setDestination(destination);
        attr.setCluster(cluster);
        attr.setDurationHours(durationHours);
        attr.setBestSeason(bestSeason);
        attr.setTravelTimeMin(travelTimeMin);
        attr.setPopularity(popularity);
        attr.setDescription(description);
        return attr;
    }

    @Override
    public void run(String... args) throws Exception {
        System.out.println("🚀 LOADING COMPLETE INDIA DATABASE...");
        
        if (repository.count() == 0) {
            
            // LEH LADAKH - 12 Attractions
            loadLehLadakh();
            
            // MUNNAR - 12 Attractions  
            loadMunnar();
            
            // HYDERABAD - 12 Attractions
            loadHyderabad();
            
            // LONAVALA - 12 Attractions
            loadLonavala();
            
            // OOTY - 12 Attractions
            loadOoty();
            loadCoorg();
            loadAgra();
            loadHampi();
            loadJaisalmer();
            loadMysore();
            loadJodhpur();
            loadUdaipur();
            loadKerala();
            loadDelhi();
            loadMumbai();
            loadJaipur();
            loadGoa();
            loadRishikesh();
            loadVaranasi();
            loadManali();
        }
        
        System.out.println("✅ TOTAL Attractions: " + repository.count());
        System.out.println("🎉 DATABASE LOADED SUCCESSFULLY!");
    }
    
    private void loadLehLadakh() {
        repository.save(createAttraction("Pangong Lake", "Leh Ladakh", "Natural", 4.0, "Jun-Sep", 300.0, 10, "Color-changing 3 Idiots lake"));
        repository.save(createAttraction("Nubra Valley", "Leh Ladakh", "Natural", 5.0, "Jun-Sep", 150.0, 10, "Bactrian camels + sand dunes"));
        repository.save(createAttraction("Magnetic Hill", "Leh Ladakh", "Natural", 1.0, "Jun-Sep", 120.0, 9, "Gravity-defying optical illusion"));
        repository.save(createAttraction("Shanti Stupa", "Leh Ladakh", "Religious", 1.5, "Jun-Sep", 10.0, 9, "Peace pagoda with city views"));
        repository.save(createAttraction("Leh Palace", "Leh Ladakh", "Historical", 1.5, "Jun-Sep", 5.0, 8, "9-story royal palace museum"));
        repository.save(createAttraction("Khardung La Pass", "Leh Ladakh", "Natural", 2.0, "Jun-Sep", 80.0, 10, "World's highest motorable pass"));
        repository.save(createAttraction("Thiksey Monastery", "Leh Ladakh", "Religious", 2.0, "Jun-Sep", 15.0, 8, "Mini Potala Palace"));
        repository.save(createAttraction("Hemis Monastery", "Leh Ladakh", "Religious", 2.0, "Jun-Sep", 45.0, 8, "Richest monastery in Ladakh"));
        repository.save(createAttraction("Diskit Monastery", "Leh Ladakh", "Religious", 1.5, "Jun-Sep", 120.0, 7, "100-ft Maitreya Buddha statue"));
        repository.save(createAttraction("Tso Moriri Lake", "Leh Ladakh", "Natural", 3.0, "Jun-Sep", 250.0, 8, "High-altitude wetland lake"));
        repository.save(createAttraction("Lamayuru Monastery", "Leh Ladakh", "Religious", 2.0, "Jun-Sep", 200.0, 7, "Moonland landscape"));
        repository.save(createAttraction("Alchi Monastery", "Leh Ladakh", "Religious", 1.5, "Jun-Sep", 120.0, 7, "Ancient Kashmiri art"));
    }
    
    private void loadMunnar() {
        repository.save(createAttraction("Tea Gardens", "Munnar", "Natural", 2.0, "Oct-Mar", 15.0, 10, "Endless rolling tea plantations"));
        repository.save(createAttraction("Mattupetty Dam", "Munnar", "Natural", 1.5, "Oct-Mar", 20.0, 9, "Boating + Echo Point"));
        repository.save(createAttraction("Eravikulam National Park", "Munnar", "Wildlife", 3.0, "Oct-Mar", 30.0, 9, "Nilgiri Tahr sanctuary"));
        repository.save(createAttraction("Echo Point", "Munnar", "Natural", 1.0, "Oct-Mar", 20.0, 8, "Shout back from mountains"));
        repository.save(createAttraction("Top Station", "Munnar", "Natural", 1.5, "Oct-Mar", 30.0, 9, "Tamil Nadu-Kerala border view"));
        repository.save(createAttraction("Spice Plantation", "Munnar", "Natural", 2.0, "Oct-Mar", 25.0, 9, "Cardamom + pepper tour"));
        repository.save(createAttraction("Kundala Lake", "Munnar", "Natural", 1.5, "Oct-Mar", 35.0, 8, "Pedal boating + shola forest"));
        repository.save(createAttraction("Pothamedu Viewpoint", "Munnar", "Natural", 1.0, "Oct-Mar", 20.0, 8, "Tea gardens + valley panorama"));
        repository.save(createAttraction("Lakkam Waterfalls", "Munnar", "Natural", 1.5, "Oct-Mar", 40.0, 7, "Hidden jungle cascade"));
        repository.save(createAttraction("Photo Point", "Munnar", "Natural", 0.5, "Oct-Mar", 15.0, 8, "Classic tea garden selfie spot"));
        repository.save(createAttraction("Rose Garden", "Munnar", "Natural", 1.0, "Oct-Mar", 10.0, 7, "100+ rose varieties"));
        repository.save(createAttraction("Hydel Park", "Munnar", "Natural", 1.0, "Oct-Mar", 25.0, 7, "Water theme park + boating"));
    }
    
    private void loadHyderabad() {
        repository.save(createAttraction("Charminar", "Hyderabad", "Historical", 1.5, "Oct-Mar", 10.0, 10, "Iconic 4-minaret monument"));
        repository.save(createAttraction("Golconda Fort", "Hyderabad", "Historical", 3.0, "Oct-Mar", 30.0, 9, "Acoustic marvel + diamonds"));
        repository.save(createAttraction("Salar Jung Museum", "Hyderabad", "Historical", 2.5, "Oct-Mar", 15.0, 9, "World's largest private collection"));
        repository.save(createAttraction("Chowmahalla Palace", "Hyderabad", "Historical", 2.0, "Oct-Mar", 20.0, 9, "Nizam's royal residence"));
        repository.save(createAttraction("Ramoji Film City", "Hyderabad", "Entertainment", 4.0, "Oct-Mar", 60.0, 10, "World's largest film studio"));
        repository.save(createAttraction("Hussain Sagar Lake", "Hyderabad", "Natural", 1.5, "All Year", 15.0, 8, "Buddha statue + boating"));
        repository.save(createAttraction("Birla Mandir", "Hyderabad", "Religious", 2.0, "All Year", 20.0, 9, "Marble temple + city views"));
        repository.save(createAttraction("Qutub Shahi Tombs", "Hyderabad", "Historical", 2.0, "Oct-Mar", 25.0, 8, "Royal necropolis"));
        repository.save(createAttraction("Nehru Zoological Park", "Hyderabad", "Wildlife", 3.0, "Oct-Mar", 25.0, 8, "Tiger safari + nocturnal house"));
        repository.save(createAttraction("Lumbini Park", "Hyderabad", "Entertainment", 1.5, "All Year", 10.0, 7, "Laser show + musical fountain"));
        repository.save(createAttraction("Snow World", "Hyderabad", "Entertainment", 2.0, "All Year", 15.0, 8, "Indoor snow theme park"));
        repository.save(createAttraction("Paradise Biryani", "Hyderabad", "Food", 1.5, "All Year", 20.0, 10, "Original Hyderabadi biryani"));
    }
    
    private void loadLonavala() {
        repository.save(createAttraction("Bhushi Dam", "Lonavala", "Natural", 1.5, "Jun-Sep", 10.0, 9, "Waterfall + picnic spot"));
        repository.save(createAttraction("Lohagad Fort", "Lonavala", "Historical", 3.0, "Oct-Mar", 25.0, 9, "Iron fort trek"));
        repository.save(createAttraction("Karla Caves", "Lonavala", "Historical", 2.0, "Oct-Mar", 20.0, 8, "Buddhist rock-cut caves"));
        repository.save(createAttraction("Tiger's Leap", "Lonavala", "Natural", 1.0, "Jun-Sep", 15.0, 9, "Valley viewpoint"));
        repository.save(createAttraction("Rajmachi Point", "Lonavala", "Natural", 1.5, "Oct-Mar", 20.0, 8, "Fort + valley panorama"));
        repository.save(createAttraction("Kune Waterfalls", "Lonavala", "Natural", 1.0, "Jun-Sep", 10.0, 8, "Highest in Lonavala"));
        repository.save(createAttraction("Lion's Point", "Lonavala", "Natural", 1.0, "All Year", 25.0, 8, "Sunrise viewpoint"));
        repository.save(createAttraction("Della Adventure Park", "Lonavala", "Entertainment", 3.0, "All Year", 15.0, 9, "Asia's extreme adventure park"));
        repository.save(createAttraction("Pawna Lake", "Lonavala", "Natural", 2.0, "Oct-Mar", 40.0, 8, "Camping + water sports"));
        repository.save(createAttraction("Ryewood Park", "Lonavala", "Natural", 1.0, "All Year", 5.0, 7, "Japanese garden + boating"));
        repository.save(createAttraction("Celebrity Wax Museum", "Lonavala", "Entertainment", 1.5, "All Year", 10.0, 7, "Bollywood + Hollywood wax statues"));
        repository.save(createAttraction("Wet 'n' Wild", "Lonavala", "Entertainment", 2.5, "All Year", 15.0, 8, "Water slides + wave pool"));
    }
    
    private void loadOoty() {
        repository.save(createAttraction("Botanical Gardens", "Ooty", "Natural", 2.0, "Oct-Mar", 10.0, 9, "Fossil tree + flower show"));
        repository.save(createAttraction("Government Rose Garden", "Ooty", "Natural", 1.5, "Oct-Mar", 5.0, 9, "20,000 rose varieties"));
        repository.save(createAttraction("Ooty Lake", "Ooty", "Natural", 2.0, "Oct-Mar", 10.0, 10, "Boating + horse riding"));
        repository.save(createAttraction("Thread Garden", "Ooty", "Natural", 1.0, "All Year", 5.0, 8, "Thread sculptures of plants"));
        repository.save(createAttraction("Doddabetta Peak", "Ooty", "Natural", 1.5, "Oct-Mar", 20.0, 9, "Nilgiri highest point"));
        repository.save(createAttraction("Pykara Falls", "Ooty", "Natural", 1.5, "Oct-Mar", 25.0, 8, "Shooting star waterfall"));
        repository.save(createAttraction("9th Mile (Shooting Spot)", "Ooty", "Natural", 1.0, "All Year", 15.0, 8, "Film location + eucalyptus"));
        repository.save(createAttraction("Emerald Lake", "Ooty", "Natural", 1.5, "Oct-Mar", 20.0, 8, "Mirror lake reflection"));
        repository.save(createAttraction("St. Stephen's Church", "Ooty", "Religious", 1.0, "All Year", 10.0, 7, "British-era stone church"));
        repository.save(createAttraction("Toy Train (Nilgiri Mountain Railway)", "Ooty", "Entertainment", 3.0, "All Year", 10.0, 10, "UNESCO heritage steam train"));
        repository.save(createAttraction("Avalanche Lake", "Ooty", "Natural", 2.0, "Oct-Mar", 30.0, 8, "Trout fishing + nature walk"));
        repository.save(createAttraction("Pine Forest", "Ooty", "Natural", 1.0, "Oct-Mar", 25.0, 8, "Cinematic pine tree backdrop"));
    }
    // Add these BEFORE the final closing brace }
private void loadCoorg() {
    repository.save(createAttraction("Abbey Falls", "Coorg", "Natural", 1.5, "Oct-Mar", 20.0, 9, "Coffee plantation waterfall"));
    repository.save(createAttraction("Raja's Seat", "Coorg", "Natural", 1.0, "Oct-Mar", 10.0, 8, "Sunset viewpoint"));
    repository.save(createAttraction("Dubare Elephant Camp", "Coorg", "Wildlife", 2.0, "Oct-Mar", 30.0, 9, "Elephant ride + coracle"));
    repository.save(createAttraction("Nisargadhama", "Coorg", "Natural", 1.5, "Oct-Mar", 35.0, 8, "Bamboo forest island"));
    repository.save(createAttraction("Iruppu Falls", "Coorg", "Natural", 1.5, "Oct-Mar", 45.0, 8, "Jungle waterfall"));
    repository.save(createAttraction("Namdroling Monastery", "Coorg", "Religious", 2.0, "All Year", 25.0, 8, "Golden Temple"));
    repository.save(createAttraction("Coffee Plantation Tour", "Coorg", "Natural", 2.0, "Oct-Mar", 15.0, 9, "Arabica + Robusta tasting"));
    repository.save(createAttraction("Mandalpatti", "Coorg", "Natural", 2.5, "Oct-Mar", 40.0, 8, "Jeep safari + grasslands"));
    repository.save(createAttraction("Talacauvery", "Coorg", "Religious", 2.0, "Oct-Mar", 60.0, 7, "Cauvery river origin"));
    repository.save(createAttraction("Bhagamandala", "Coorg", "Religious", 1.5, "Oct-Mar", 50.0, 7, "Temple river confluence"));
    repository.save(createAttraction("Chettalli", "Coorg", "Natural", 1.0, "Oct-Mar", 40.0, 7, "Coffee estate village"));
    repository.save(createAttraction("Tadiandamol Peak", "Coorg", "Natural", 3.0, "Oct-Mar", 45.0, 8, "Coorg's highest peak"));
}

private void loadAgra() {
    repository.save(createAttraction("Taj Mahal", "Agra", "Historical", 3.0, "Oct-Mar", 10.0, 10, "7 Wonders marble mausoleum"));
    repository.save(createAttraction("Agra Fort", "Agra", "Historical", 2.5, "Oct-Mar", 15.0, 9, "Red sandstone Mughal fort"));
    repository.save(createAttraction("Fatehpur Sikri", "Agra", "Historical", 3.0, "Oct-Mar", 40.0, 9, "Abandoned Mughal city"));
    repository.save(createAttraction("Mehtab Bagh", "Agra", "Natural", 1.5, "Oct-Mar", 20.0, 9, "Taj sunset gardens"));
    repository.save(createAttraction("Itimad-ud-Daulah", "Agra", "Historical", 1.5, "Oct-Mar", 25.0, 8, "Baby Taj marble tomb"));
    repository.save(createAttraction("Jama Masjid", "Agra", "Religious", 1.0, "All Year", 10.0, 7, "17th century mosque"));
    repository.save(createAttraction("Mughal Heritage Walk", "Agra", "Historical", 2.0, "Oct-Mar", 5.0, 8, "Chandni Chowk lanes"));
    repository.save(createAttraction("Sikandra", "Agra", "Historical", 2.0, "Oct-Mar", 30.0, 8, "Akbar's Tomb"));
    repository.save(createAttraction("Mariam's Tomb", "Agra", "Historical", 1.5, "Oct-Mar", 25.0, 7, "Shah Jahan's stepmother"));
    repository.save(createAttraction("Chini ka Rauza", "Agra", "Historical", 1.0, "Oct-Mar", 20.0, 7, "China tomb tiled mausoleum"));
    repository.save(createAttraction("Dayal Bagh", "Agra", "Religious", 1.5, "All Year", 15.0, 7, "Modern white marble temple"));
    repository.save(createAttraction("Kinari Bazaar", "Agra", "Shopping", 2.0, "All Year", 10.0, 8, "Petha sweets + marble crafts"));
}

private void loadHampi() {
    repository.save(createAttraction("Virupaksha Temple", "Hampi", "Religious", 2.0, "Oct-Mar", 5.0, 10, "Active 7th century temple"));
    repository.save(createAttraction("Vittala Temple", "Hampi", "Historical", 2.5, "Oct-Mar", 10.0, 10, "Musical pillars + stone chariot"));
    repository.save(createAttraction("Hazara Rama Temple", "Hampi", "Historical", 1.5, "Oct-Mar", 8.0, 9, "Ramayana carvings"));
    repository.save(createAttraction("Hemakuta Hill", "Hampi", "Natural", 1.5, "Oct-Mar", 5.0, 8, "Sunrise temple cluster"));
    repository.save(createAttraction("Achyutaraya Temple", "Hampi", "Historical", 1.5, "Oct-Mar", 15.0, 8, "Market street ruins"));
    repository.save(createAttraction("Coracle Ride", "Hampi", "Entertainment", 1.0, "Oct-Mar", 20.0, 9, "Tungabhadra river boat"));
    repository.save(createAttraction("Matanga Hill", "Hampi", "Natural", 1.5, "Oct-Mar", 5.0, 8, "Sunset over ruins"));
    repository.save(createAttraction("Vijaya Vittala Temple", "Hampi", "Historical", 2.0, "Oct-Mar", 10.0, 9, "Royal enclosure"));
    repository.save(createAttraction("King's Balance", "Hampi", "Historical", 0.5, "Oct-Mar", 15.0, 7, "Weighing diamond scale"));
    repository.save(createAttraction("Lotus Mahal", "Hampi", "Historical", 1.0, "Oct-Mar", 12.0, 8, "Symmetric pleasure pavilion"));
    repository.save(createAttraction("Elephant Stables", "Hampi", "Historical", 1.0, "Oct-Mar", 10.0, 8, "Vijayanagara stables"));
    repository.save(createAttraction("Badami Watchtower", "Hampi", "Historical", 1.5, "Oct-Mar", 20.0, 7, "Panoramic ruins view"));
}

private void loadJaisalmer() {
    repository.save(createAttraction("Jaisalmer Fort", "Jaisalmer", "Historical", 3.0, "Oct-Mar", 5.0, 10, "Living golden sandstone fort"));
    repository.save(createAttraction("Patwon Ki Haveli", "Jaisalmer", "Historical", 2.0, "Oct-Mar", 10.0, 9, "Richest merchant mansion"));
    repository.save(createAttraction("Salim Singh Ki Haveli", "Jaisalmer", "Historical", 1.5, "Oct-Mar", 8.0, 9, "Peacock roof haveli"));
    repository.save(createAttraction("Nathmal Ki Haveli", "Jaisalmer", "Historical", 1.5, "Oct-Mar", 10.0, 8, "Miniature art carvings"));
    repository.save(createAttraction("Sam Sand Dunes", "Jaisalmer", "Natural", 3.0, "Oct-Mar", 45.0, 10, "Camel safari + sunset"));
    repository.save(createAttraction("Khaba Fort", "Jaisalmer", "Historical", 2.0, "Oct-Mar", 60.0, 8, "Abandoned village ruins"));
    repository.save(createAttraction("Bada Bagh", "Jaisalmer", "Historical", 2.0, "Oct-Mar", 25.0, 9, "Royal cenotaphs sunset"));
    repository.save(createAttraction("Gadisar Lake", "Jaisalmer", "Natural", 1.5, "Oct-Mar", 15.0, 8, "Ancient water reservoir"));
    repository.save(createAttraction("Desert National Park", "Jaisalmer", "Wildlife", 3.0, "Oct-Mar", 80.0, 7, "Fossil desert safari"));
    repository.save(createAttraction("Kuldhara Village", "Jaisalmer", "Historical", 2.0, "Oct-Mar", 40.0, 8, "Haunted abandoned village"));
    repository.save(createAttraction("Mandir Palace", "Jaisalmer", "Historical", 1.5, "Oct-Mar", 5.0, 7, "Royal summer palace"));
    repository.save(createAttraction("Thar Desert Jeep Safari", "Jaisalmer", "Entertainment", 2.5, "Oct-Mar", 50.0, 9, "Off-road desert adventure"));
}

private void loadMysore() {
    repository.save(createAttraction("Mysore Palace", "Mysore", "Historical", 2.5, "Oct-Mar", 10.0, 10, "Royal durbar hall + lights"));
    repository.save(createAttraction("Chamundi Hills", "Mysore", "Religious", 2.0, "Oct-Mar", 20.0, 9, "Goddess temple + view"));
    repository.save(createAttraction("Brindavan Gardens", "Mysore", "Natural", 1.5, "All Year", 15.0, 9, "Musical fountain show"));
    repository.save(createAttraction("Sri Chamarajendra Zoo", "Mysore", "Wildlife", 2.5, "Oct-Mar", 10.0, 8, "Tiger + lion safari"));
    repository.save(createAttraction("St. Philomena's Church", "Mysore", "Religious", 1.5, "All Year", 15.0, 8, "Neo-Gothic cathedral"));
    repository.save(createAttraction("Jaganmohan Palace", "Mysore", "Historical", 1.5, "Oct-Mar", 10.0, 7, "Art gallery + royal artifacts"));
    repository.save(createAttraction("Devaraja Market", "Mysore", "Shopping", 2.0, "All Year", 5.0, 8, "Silk + sandalwood bazaar"));
    repository.save(createAttraction("Rail Museum", "Mysore", "Entertainment", 1.5, "All Year", 10.0, 7, "Vintage locomotives"));
    repository.save(createAttraction("Mysore Silk Factory", "Mysore", "Shopping", 1.5, "All Year", 15.0, 8, "Live weaving demo"));
    repository.save(createAttraction("Lalitha Mahal Palace", "Mysore", "Historical", 2.0, "Oct-Mar", 20.0, 8, "British-style luxury hotel"));
    repository.save(createAttraction("Kukkarahalli Lake", "Mysore", "Natural", 1.0, "All Year", 15.0, 7, "Birdwatching + walking"));
    repository.save(createAttraction("Dussera Exhibition", "Mysore", "Entertainment", 3.0, "Oct", 10.0, 9, "Royal festival expo"));
}
private void loadJodhpur() {
    repository.save(createAttraction("Mehrangarh Fort", "Jodhpur", "Historical", 3.0, "Oct-Mar", 10.0, 10, "Majestic hilltop fortress"));
    repository.save(createAttraction("Jaswant Thada", "Jodhpur", "Historical", 1.5, "Oct-Mar", 5.0, 9, "White marble memorial"));
    repository.save(createAttraction("Umaid Bhawan Palace", "Jodhpur", "Historical", 2.0, "Oct-Mar", 15.0, 9, "Art deco royal palace"));
    repository.save(createAttraction("Blue City Walk", "Jodhpur", "Historical", 2.0, "Oct-Mar", 5.0, 8, "Painted blue house lanes"));
    repository.save(createAttraction("Mandore Gardens", "Jodhpur", "Historical", 1.5, "Oct-Mar", 20.0, 8, "Royal cenotaphs"));
    repository.save(createAttraction("Clock Tower", "Jodhpur", "Historical", 1.0, "All Year", 10.0, 8, "Sardar Market center"));
    repository.save(createAttraction("Toorji Ka Jhalra", "Jodhpur", "Historical", 1.0, "Oct-Mar", 15.0, 7, "Stepwell architecture"));
    repository.save(createAttraction("Balsamand Lake", "Jodhpur", "Natural", 1.5, "Oct-Mar", 20.0, 7, "Lake palace gardens"));
    repository.save(createAttraction("Rao Jodha Desert Rock Park", "Jodhpur", "Natural", 2.0, "Oct-Mar", 10.0, 8, "Desert flora safari"));
    repository.save(createAttraction("Sardar Samand Lake Palace", "Jodhpur", "Historical", 2.5, "Oct-Mar", 30.0, 7, "Leopard safari palace"));
    repository.save(createAttraction("Ghanta Ghar Market", "Jodhpur", "Shopping", 2.0, "All Year", 5.0, 8, "Spices + handicrafts"));
    repository.save(createAttraction("Flying Fox Zip Line", "Jodhpur", "Entertainment", 2.0, "All Year", 10.0, 8, "Fort adventure zip"));
}

private void loadUdaipur() {
    repository.save(createAttraction("City Palace", "Udaipur", "Historical", 3.0, "Oct-Mar", 10.0, 10, "Largest palace complex"));
    repository.save(createAttraction("Lake Pichola", "Udaipur", "Natural", 2.0, "Oct-Mar", 5.0, 10, "Lake Palace boat ride"));
    repository.save(createAttraction("Jag Mandir", "Udaipur", "Historical", 2.0, "Oct-Mar", 20.0, 9, "Lake island palace"));
    repository.save(createAttraction("Saheliyon Ki Bari", "Udaipur", "Natural", 1.5, "Oct-Mar", 10.0, 9, "Queens garden fountains"));
    repository.save(createAttraction("Bagore Ki Haveli", "Udaipur", "Historical", 1.5, "Oct-Mar", 5.0, 8, "Puppet show museum"));
    repository.save(createAttraction("Fateh Sagar Lake", "Udaipur", "Natural", 1.5, "Oct-Mar", 15.0, 8, "Solar observatory boat"));
    repository.save(createAttraction("Monsoon Palace", "Udaipur", "Historical", 2.0, "Oct-Mar", 25.0, 8, "Hilltop sunset palace"));
    repository.save(createAttraction("Eklingji Temple", "Udaipur", "Religious", 2.0, "Oct-Mar", 30.0, 7, "Shiva marble temple"));
    repository.save(createAttraction("Kumbhalgarh Fort", "Udaipur", "Historical", 3.0, "Oct-Mar", 60.0, 9, "Great Wall of India"));
    repository.save(createAttraction("Jagdish Temple", "Udaipur", "Religious", 1.5, "All Year", 5.0, 8, "Indo-Islamic architecture"));
    repository.save(createAttraction("Hathi Pol Bazaar", "Udaipur", "Shopping", 2.0, "All Year", 5.0, 8, "Lake Pichola markets"));
    repository.save(createAttraction("Vintage Car Museum", "Udaipur", "Entertainment", 1.0, "All Year", 10.0, 7, "Royal car collection"));
}

private void loadKerala() {
    repository.save(createAttraction("Alleppey Backwaters", "Kerala", "Natural", 4.0, "Oct-Mar", 20.0, 10, "Houseboat cruise"));
    repository.save(createAttraction("Munnar Tea Gardens", "Kerala", "Natural", 2.5, "Oct-Mar", 30.0, 10, "Rolling hill plantations"));
    repository.save(createAttraction("Periyar Wildlife Sanctuary", "Kerala", "Wildlife", 3.0, "Oct-Mar", 40.0, 9, "Tiger reserve boat safari"));
    repository.save(createAttraction("Kochi Fort", "Kerala", "Historical", 2.0, "All Year", 10.0, 8, "Chinese fishing nets"));
    repository.save(createAttraction("Athirappilly Waterfalls", "Kerala", "Natural", 2.0, "Jun-Sep", 60.0, 9, "Niagara of South India"));
    repository.save(createAttraction("Varkala Beach", "Kerala", "Natural", 2.0, "Oct-Mar", 80.0, 9, "Cliff top beach"));
    repository.save(createAttraction("Fort Kochi Walking Tour", "Kerala", "Historical", 2.5, "All Year", 5.0, 8, "Jewish Synagogue + colonial"));
    repository.save(createAttraction("Mattancherry Palace", "Kerala", "Historical", 1.5, "All Year", 10.0, 7, "Dutch Palace murals"));
    repository.save(createAttraction("Padmanabhaswamy Temple", "Kerala", "Religious", 2.0, "All Year", 15.0, 9, "World's richest temple"));
    repository.save(createAttraction("Kovalam Beach", "Kerala", "Natural", 2.0, "Oct-Mar", 20.0, 8, "Lighthouse beach"));
    repository.save(createAttraction("Spice Plantation Tour", "Kerala", "Natural", 2.0, "Oct-Mar", 25.0, 8, "Cardamom + pepper"));
    repository.save(createAttraction("Theyyam Dance Performance", "Kerala", "Entertainment", 2.0, "Oct-Dec", 30.0, 8, "Ritual folk dance"));
}
private void loadDelhi() {
    repository.save(createAttraction("Red Fort", "Delhi", "Historical", 3.0, "Oct-Mar", 10.0, 10, "Mughal emperor Shah Jahan masterpiece"));
    repository.save(createAttraction("India Gate", "Delhi", "Historical", 1.5, "All Year", 15.0, 10, "War memorial + evening lights"));
    repository.save(createAttraction("Qutub Minar", "Delhi", "Historical", 2.0, "Oct-Mar", 20.0, 9, "World's tallest brick minaret"));
    repository.save(createAttraction("Humayun's Tomb", "Delhi", "Historical", 2.5, "Oct-Mar", 15.0, 9, "Taj Mahal predecessor"));
    repository.save(createAttraction("Jama Masjid", "Delhi", "Religious", 1.5, "All Year", 10.0, 9, "India's largest mosque"));
    repository.save(createAttraction("Lotus Temple", "Delhi", "Religious", 2.0, "Oct-Mar", 25.0, 9, "Bahai lotus flower architecture"));
    repository.save(createAttraction("Akshardham Temple", "Delhi", "Religious", 3.0, "Oct-Mar", 30.0, 10, "Musical fountain + exhibitions"));
    repository.save(createAttraction("Chandni Chowk", "Delhi", "Shopping", 2.5, "All Year", 5.0, 9, "Street food + sari markets"));
    repository.save(createAttraction("Connaught Place", "Delhi", "Shopping", 2.0, "All Year", 10.0, 8, "Colonial shopping + dining"));
    repository.save(createAttraction("Lodhi Gardens", "Delhi", "Natural", 2.0, "Oct-Mar", 15.0, 8, "Tomb ruins + morning walks"));
    repository.save(createAttraction("Rashtrapati Bhavan", "Delhi", "Historical", 2.0, "Oct-Mar", 20.0, 8, "President's House + gardens"));
    repository.save(createAttraction("Purana Qila", "Delhi", "Historical", 2.0, "Oct-Mar", 20.0, 8, "Old Fort + sound & light"));
}

private void loadMumbai() {
    repository.save(createAttraction("Gateway of India", "Mumbai", "Historical", 1.5, "Oct-Mar", 10.0, 10, "Indo-Saracenic arch monument"));
    repository.save(createAttraction("Marine Drive", "Mumbai", "Natural", 2.0, "All Year", 15.0, 10, "Queen's Necklace sunset"));
    repository.save(createAttraction("Elephanta Caves", "Mumbai", "Historical", 3.0, "Oct-Mar", 60.0, 9, "Rock-cut Shiva temple"));
    repository.save(createAttraction("Chhatrapati Shivaji Terminus", "Mumbai", "Historical", 1.5, "All Year", 10.0, 9, "UNESCO Gothic railway station"));
    repository.save(createAttraction("Haji Ali Dargah", "Mumbai", "Religious", 2.0, "All Year", 20.0, 9, "Sea causeway mosque"));
    repository.save(createAttraction("Bandra-Worli Sea Link", "Mumbai", "Natural", 1.0, "All Year", 30.0, 8, "Cable-stayed bridge drive"));
    repository.save(createAttraction("Colaba Causeway", "Mumbai", "Shopping", 2.0, "All Year", 15.0, 8, "Street shopping + antiques"));
    repository.save(createAttraction("Sanjay Gandhi National Park", "Mumbai", "Natural", 3.0, "Oct-Mar", 25.0, 8, "Kanheri caves + monkeys"));
    repository.save(createAttraction("Juhu Beach", "Mumbai", "Natural", 2.0, "All Year", 30.0, 8, "Sunset + street food"));
    repository.save(createAttraction("Dhobi Ghat", "Mumbai", "Entertainment", 1.0, "All Year", 20.0, 7, "Open-air laundry washing"));
    repository.save(createAttraction("Babulnath Temple", "Mumbai", "Religious", 1.5, "All Year", 15.0, 7, "Sea-facing Shiva shrine"));
    repository.save(createAttraction("Film City", "Mumbai", "Entertainment", 3.0, "All Year", 40.0, 8, "Bollywood studio tour"));
}
private void loadJaipur() {
    repository.save(createAttraction("Amer Fort", "Jaipur", "Historical", 3.0, "Oct-Mar", 15.0, 10, "Majestic hilltop Rajput fort"));
    repository.save(createAttraction("Hawa Mahal", "Jaipur", "Historical", 1.5, "Oct-Mar", 10.0, 10, "Palace of Winds honeycomb facade"));
    repository.save(createAttraction("City Palace", "Jaipur", "Historical", 2.5, "Oct-Mar", 5.0, 9, "Royal residence + museum"));
    repository.save(createAttraction("Jantar Mantar", "Jaipur", "Historical", 2.0, "Oct-Mar", 5.0, 9, "World's largest stone observatory"));
    repository.save(createAttraction("Nahargarh Fort", "Jaipur", "Historical", 2.0, "Oct-Mar", 20.0, 9, "Sunset city views"));
    repository.save(createAttraction("Jaigarh Fort", "Jaipur", "Historical", 2.5, "Oct-Mar", 20.0, 8, "World's largest cannon on wheels"));
    repository.save(createAttraction("Jal Mahal", "Jaipur", "Historical", 1.0, "Oct-Mar", 15.0, 9, "Floating lake palace"));
    repository.save(createAttraction("Albert Hall Museum", "Jaipur", "Historical", 2.0, "Oct-Mar", 10.0, 8, "Indo-Saracenic architecture"));
    repository.save(createAttraction("Birla Mandir", "Jaipur", "Religious", 2.0, "Oct-Mar", 20.0, 8, "White marble Lakshmi temple"));
    repository.save(createAttraction("Patrika Gate", "Jaipur", "Entertainment", 1.0, "All Year", 15.0, 8, "Floral art gate selfie spot"));
    repository.save(createAttraction("Chandpole Bazaar", "Jaipur", "Shopping", 2.0, "All Year", 5.0, 8, "Handicrafts + textiles"));
    repository.save(createAttraction("Panna Meena Ka Kund", "Jaipur", "Historical", 1.0, "Oct-Mar", 15.0, 7, "Architectural stepwell"));
}

private void loadGoa() {
    repository.save(createAttraction("Baga Beach", "Goa", "Natural", 2.5, "Nov-Feb", 20.0, 10, "Party beach + water sports"));
    repository.save(createAttraction("Calangute Beach", "Goa", "Natural", 2.0, "Nov-Feb", 25.0, 9, "Queen of Goan beaches"));
    repository.save(createAttraction("Anjuna Beach", "Goa", "Natural", 2.0, "Nov-Feb", 30.0, 9, "Flea market + hippie vibes"));
    repository.save(createAttraction("Fort Aguada", "Goa", "Historical", 2.0, "Oct-Mar", 30.0, 9, "Portuguese lighthouse fort"));
    repository.save(createAttraction("Basilica of Bom Jesus", "Goa", "Religious", 2.0, "Oct-Mar", 25.0, 9, "UNESCO St. Francis Xavier"));
    repository.save(createAttraction("Se Cathedral", "Goa", "Religious", 1.5, "Oct-Mar", 25.0, 8, "Largest church in Asia"));
    repository.save(createAttraction("Dudhsagar Falls", "Goa", "Natural", 3.0, "Jun-Sep", 80.0, 9, "4-tier milky waterfall"));
    repository.save(createAttraction("Palolem Beach", "Goa", "Natural", 2.5, "Nov-Feb", 60.0, 9, "Paradise crescent beach"));
    repository.save(createAttraction("Chapora Fort", "Goa", "Historical", 1.5, "All Year", 40.0, 9, "Dil Chahta Hai fort"));
    repository.save(createAttraction("Vagator Beach", "Goa", "Natural", 2.0, "Nov-Feb", 45.0, 8, "Cliff top views"));
    repository.save(createAttraction("Grand Island", "Goa", "Entertainment", 4.0, "Nov-Feb", 40.0, 8, "Dolphin watching + scuba"));
    repository.save(createAttraction("Fontainhas", "Goa", "Historical", 2.0, "All Year", 25.0, 8, "Portuguese Latin quarter"));
}

private void loadRishikesh() {
    repository.save(createAttraction("Laxman Jhula", "Rishikesh", "Religious", 1.5, "Oct-Mar", 5.0, 10, "Iconic suspension bridge"));
    repository.save(createAttraction("Ram Jhula", "Rishikesh", "Religious", 1.5, "Oct-Mar", 10.0, 9, "Temple lined iron bridge"));
    repository.save(createAttraction("Triveni Ghat", "Rishikesh", "Religious", 2.0, "All Year", 5.0, 9, "Ganga Aarti evening ritual"));
    repository.save(createAttraction("Beatles Ashram", "Rishikesh", "Historical", 2.0, "Oct-Mar", 15.0, 9, "Maharishi Mahesh Yogi retreat"));
    repository.save(createAttraction("Neer Garh Waterfall", "Rishikesh", "Natural", 3.0, "Mar-Jun", 30.0, 8, "Hidden jungle cascade"));
    repository.save(createAttraction("Kaudiyala", "Rishikesh", "Entertainment", 3.0, "All Year", 25.0, 9, "White water rafting"));
    repository.save(createAttraction("Parmarth Niketan", "Rishikesh", "Religious", 2.0, "All Year", 10.0, 8, "World's largest yoga ashram"));
    repository.save(createAttraction("Gita Bhawan", "Rishikesh", "Religious", 1.5, "All Year", 10.0, 7, "Bhagavad Gita temple"));
    repository.save(createAttraction("Bharat Mandir", "Rishikesh", "Religious", 1.0, "All Year", 15.0, 7, "Ancient Lord Rama temple"));
    repository.save(createAttraction("Shivpuri", "Rishikesh", "Entertainment", 3.0, "All Year", 20.0, 8, "Rafting + adventure camp"));
    repository.save(createAttraction("Kunjapuri Temple", "Rishikesh", "Religious", 2.0, "Oct-Mar", 25.0, 7, "Sunrise Himalayan views"));
    repository.save(createAttraction("Rajaji National Park", "Rishikesh", "Wildlife", 4.0, "Nov-Feb", 40.0, 8, "Elephant + tiger safari"));
}
private void loadVaranasi() {
    repository.save(createAttraction("Kashi Vishwanath Temple", "Varanasi", "Religious", 2.5, "Oct-Mar", 5.0, 10, "12 Jyotirlinga golden spire"));
    repository.save(createAttraction("Dashashwamedh Ghat", "Varanasi", "Religious", 2.0, "Oct-Mar", 10.0, 10, "Evening Ganga Aarti spectacle"));
    repository.save(createAttraction("Manikarnika Ghat", "Varanasi", "Religious", 1.5, "All Year", 15.0, 9, "Eternal fire cremation ghat"));
    repository.save(createAttraction("Assi Ghat", "Varanasi", "Religious", 2.0, "Oct-Mar", 20.0, 9, "Sunrise yoga + boat rides"));
    repository.save(createAttraction("Sarnath", "Varanasi", "Historical", 3.0, "Oct-Mar", 30.0, 9, "Buddha's first sermon stupa"));
    repository.save(createAttraction("Ganga Boat Ride", "Varanasi", "Entertainment", 2.0, "Oct-Mar", 10.0, 10, "84 ghats sunrise cruise"));
    repository.save(createAttraction("Annapurna Temple", "Varanasi", "Religious", 1.5, "All Year", 10.0, 8, "Gold-plated shivalinga"));
    repository.save(createAttraction("Durga Temple", "Varanasi", "Religious", 1.5, "Oct-Mar", 20.0, 8, "Monkey temple red structure"));
    repository.save(createAttraction("Tulsi Manas Temple", "Varanasi", "Religious", 1.5, "All Year", 15.0, 8, "Ramcharitmanas marble carvings"));
    repository.save(createAttraction("Bharat Mata Temple", "Varanasi", "Religious", 1.0, "All Year", 15.0, 7, "Relief map of India marble"));
    repository.save(createAttraction("Ramnagar Fort", "Varanasi", "Historical", 2.0, "Oct-Mar", 25.0, 8, "Maharaja museum + Ramlila"));
    repository.save(createAttraction("Banaras Hindu University", "Varanasi", "Historical", 2.0, "Oct-Mar", 20.0, 8, "New Vishwanath + art gallery"));
}
private void loadManali() {
    repository.save(createAttraction("Hadimba Temple", "Manali", "Religious", 1.5, "Apr-Jun", 10.0, 10, "Ancient deodar temple cave"));
    repository.save(createAttraction("Solang Valley", "Manali", "Entertainment", 3.0, "Apr-Jun", 20.0, 10, "Paragliding + adventure sports"));
    repository.save(createAttraction("Rohtang Pass", "Manali", "Natural", 3.0, "May-Oct", 50.0, 10, "Snow point + high altitude pass"));
    repository.save(createAttraction("Old Manali", "Manali", "Natural", 2.0, "Apr-Jun", 5.0, 9, "Cafes + Israeli backpacker vibe"));
    repository.save(createAttraction("Vashisht Hot Springs", "Manali", "Natural", 1.5, "All Year", 10.0, 9, "Sulphur temple baths"));
    repository.save(createAttraction("Manu Temple", "Manali", "Religious", 1.5, "Apr-Jun", 15.0, 8, "Sage Manu ancient shrine"));
    repository.save(createAttraction("Jogini Waterfall", "Manali", "Natural", 2.5, "Apr-Jun", 25.0, 9, "Short trek scenic cascade"));
    repository.save(createAttraction("Arjun Gufa", "Manali", "Historical", 1.0, "Apr-Jun", 20.0, 8, "Cave where Arjuna meditated"));
    repository.save(createAttraction("Rahala Falls", "Manali", "Natural", 1.5, "Apr-Jun", 25.0, 8, "Deodar forest waterfall"));
    repository.save(createAttraction("Naggar Castle", "Manali", "Historical", 2.0, "Oct-Mar", 30.0, 8, "Wooden Himachali architecture"));
    repository.save(createAttraction("Van Vihar", "Manali", "Natural", 1.5, "Apr-Jun", 10.0, 7, "Riverside deodar park"));
    repository.save(createAttraction("Tibetan Monastery", "Manali", "Religious", 1.5, "All Year", 10.0, 8, "Thangka paintings + prayer wheels"));
}


}

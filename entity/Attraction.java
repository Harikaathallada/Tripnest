package com.tripnest.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "attractions")
public class Attraction {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    private String name;
    private String destination;
    private String cluster;
    private double durationHours;
    private String bestSeason;
    private double travelTimeMin;
    private int popularity;
    private String description;

    // Default constructor (JPA requirement)
    public Attraction() {}

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    
    public String getDestination() { return destination; }
    public void setDestination(String destination) { this.destination = destination; }
    
    public String getCluster() { return cluster; }
    public void setCluster(String cluster) { this.cluster = cluster; }
    
    public double getDurationHours() { return durationHours; }
    public void setDurationHours(double durationHours) { this.durationHours = durationHours; }
    
    public String getBestSeason() { return bestSeason; }
    public void setBestSeason(String bestSeason) { this.bestSeason = bestSeason; }
    
    public double getTravelTimeMin() { return travelTimeMin; }
    public void setTravelTimeMin(double travelTimeMin) { this.travelTimeMin = travelTimeMin; }
    
    public int getPopularity() { return popularity; }
    public void setPopularity(int popularity) { this.popularity = popularity; }
    
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
}

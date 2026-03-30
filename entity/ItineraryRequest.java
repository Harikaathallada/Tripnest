package com.tripnest.entity;

import lombok.Data;

@Data
public class ItineraryRequest {
    private String destination;
    private int days;
    private String season;
    private String interests;      // "history,culture,food"
}

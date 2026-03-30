package com.tripnest;  // Move to root package
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication  // Scans com.tripnest.* packages
public class TripnestBackendApplication {
    public static void main(String[] args) {
        SpringApplication.run(TripnestBackendApplication.class, args);
    }
}

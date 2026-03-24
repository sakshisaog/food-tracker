package com.saksh.foodtracker;

import org.springframework.stereotype.Service;

@Service
public class AiService {

    public String predictRisk(String foodName) {

        foodName = foodName.toLowerCase();
        
        if (foodName.contains("milk") ||
                foodName.contains("paneer") ||
                foodName.contains("chicken") ||
                foodName.contains("fish")) {

            return "HIGH";
        }

        if (foodName.contains("bread") ||
                foodName.contains("rice") ||
                foodName.contains("cooked")) {

            return "MEDIUM";
        }

        return "LOW";
    }
}
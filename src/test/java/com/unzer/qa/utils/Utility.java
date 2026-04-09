package com.unzer.qa.utils;

public class Utility {

    public String normalizePrice(String price) {
        if (price == null) return "";
        
        return price
            .replace('\u00A0', ' ')      // non-breaking space -> normal space
            .replaceAll("\\s+", " ")     // collapse whitespace
            .trim();
    }
}
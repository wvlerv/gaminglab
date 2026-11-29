package com.gaminglab.product;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

public enum ProductCategory {
    DESKTOP("Desktop"),
    LAPTOP("Laptop"),
    MONITOR("Monitor"),
    STORAGE("Storage"),
    KEYBOARD("Keyboard"),
    MOUSE("Mouse"),
    MAT("Mat"),
    CONTROLLER("Controller"),
    HEADSET("Headset"),
    MICROPHONE("Microphone"),
    WEBCAM("Webcam"),
    CONSOLE("Console"),
    CHAIR("Chair"),
    DESK("Desk");

    private final String label;

    ProductCategory(String label) {
        this.label = label;
    }

    @JsonValue
    public String getLabel() {
        return label;
    }

    @JsonCreator
    public static ProductCategory fromLabel(String value) {
        if (value == null) return null;
        for (ProductCategory category : values()) {
            if (category.label.equalsIgnoreCase(value) || category.name().equalsIgnoreCase(value)) {
                return category;
            }
        }
        throw new IllegalArgumentException("Unknown product category: " + value);
    }
}

package com.example.collage_auto_parts.model;

import com.example.collage_auto_parts.AppState;
import com.example.collage_auto_parts.FileService;

import java.io.File;
import java.io.Serializable;

public class Part implements Serializable {
    private int partNumber;
    private int year;
    private String make;
    private String model;
    private String category;
    private String partName;
    private double unitPrice;

    private static int pnCounter = (int) AppState.getParts().stream().count();
    public Part( int year, String make, String model,
                String category, String partName, double unitPrice) {
        this.partNumber = (int)(Math.random() * 90000) + 10000;
        this.year = year;
        this.make = make;
        this.model = model;
        this.category = category;
        this.partName = partName;
        this.unitPrice = unitPrice;
    }

    public int getPartNumber() { return partNumber; }
    public int getYear() { return year; }
    public String getMake() { return make; }
    public String getModel() { return model; }
    public String getCategory() { return category; }
    public String getPartName() { return partName; }
    public double getUnitPrice() { return unitPrice; }

    @Override
    public String toString() {
        return partNumber + " - " + partName + " (" + make + " " + model + ", " + year + ")";
    }
}
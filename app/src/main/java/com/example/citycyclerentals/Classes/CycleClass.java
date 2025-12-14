package com.example.citycyclerentals.Classes;

import android.graphics.Bitmap;

public class CycleClass {
    private int CycleID;
    private String CycleName;
    private String CycleDescription;
    private double CyclePrice;
    private Bitmap CycleImage;
    private String CycleType;
    private int RentalStationID;

    public  CycleClass () {}

    public CycleClass(int cycleID, String cycleName, String cycleDescription, double cyclePrice, Bitmap cycleImage, String cycleType, int rentalStationID) {
        CycleID = cycleID;
        CycleName = cycleName;
        CycleDescription = cycleDescription;
        CyclePrice = cyclePrice;
        CycleImage = cycleImage;
        CycleType = cycleType;
        RentalStationID = rentalStationID;
    }

    public CycleClass(String cycleName, String cycleDescription, double cyclePrice, Bitmap cycleImage, String cycleType, int rentalStationID) {
        CycleName = cycleName;
        CycleDescription = cycleDescription;
        CyclePrice = cyclePrice;
        CycleImage = cycleImage;
        CycleType = cycleType;
        RentalStationID = rentalStationID;
    }

    public int getCycleID() {
        return CycleID;
    }

    public void setCycleID(int cycleID) {
        CycleID = cycleID;
    }

    public String getCycleName() {
        return CycleName;
    }

    public void setCycleName(String cycleName) {
        CycleName = cycleName;
    }

    public String getCycleDescription() {
        return CycleDescription;
    }

    public void setCycleDescription(String cycleDescription) {
        CycleDescription = cycleDescription;
    }

    public double getCyclePrice() {
        return CyclePrice;
    }

    public void setCyclePrice(double cyclePrice) {
        CyclePrice = cyclePrice;
    }

    public Bitmap getCycleImage() {
        return CycleImage;
    }

    public void setCycleImage(Bitmap cycleImage) {
        CycleImage = cycleImage;
    }

    public String getCycleType() {
        return CycleType;
    }

    public void setCycleType(String cycleType) {
        CycleType = cycleType;
    }

    public int getRentalStationID() {
        return RentalStationID;
    }

    public void setRentalStationID(int rentalStationID) {
        RentalStationID = rentalStationID;
    }
}

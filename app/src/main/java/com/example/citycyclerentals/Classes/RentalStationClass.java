package com.example.citycyclerentals.Classes;

public class RentalStationClass {
    private int RentalStationID;
    private String RentalStation;

    public RentalStationClass () {}

    public RentalStationClass(int rentalStationID, String rentalStation) {
        RentalStationID = rentalStationID;
        RentalStation = rentalStation;
    }

    public RentalStationClass(String rentalStation) {RentalStation = rentalStation;}

    public int getRentalStationID() {
        return RentalStationID;
    }

    public void setRentalStationID(int rentalStationID) {
        RentalStationID = rentalStationID;
    }

    public String getRentalStation() {
        return RentalStation;
    }

    public void setRentalStation(String rentalStation) {
        RentalStation = rentalStation;
    }
}

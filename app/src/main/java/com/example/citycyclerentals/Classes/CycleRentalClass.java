package com.example.citycyclerentals.Classes;

import java.util.Date;

public class CycleRentalClass {
    private int CycleRentalID;
    private int UserID;
    private int CycleID;
    private Date CycleReservedDate;
    private Date CycleRentalPlacedDate;
    private int CycleRentalSlotID;

    public CycleRentalClass() {}

    public CycleRentalClass(int cycleRentalID, int userID, int cycleID, Date cycleReservedDate, Date cycleRentalPlacedDate, int cycleRentalSlotID) {
        CycleRentalID = cycleRentalID;
        UserID = userID;
        CycleID = cycleID;
        CycleReservedDate = cycleReservedDate;
        CycleRentalPlacedDate = cycleRentalPlacedDate;
        CycleRentalSlotID = cycleRentalSlotID;
    }

    public CycleRentalClass(int userID, int cycleID, Date cycleReservedDate, Date cycleRentalPlacedDate, int cycleRentalSlotID) {
        UserID = userID;
        CycleID = cycleID;
        CycleReservedDate = cycleReservedDate;
        CycleRentalPlacedDate = cycleRentalPlacedDate;
        CycleRentalSlotID = cycleRentalSlotID;
    }

    public int getCycleRentalID() {
        return CycleRentalID;
    }

    public void setCycleRentalID(int cycleRentalID) {
        CycleRentalID = cycleRentalID;
    }

    public int getUserID() {
        return UserID;
    }

    public void setUserID(int userID) {
        UserID = userID;
    }

    public int getCycleID() {
        return CycleID;
    }

    public void setCycleID(int cycleID) {
        CycleID = cycleID;
    }

    public Date getCycleReservedDate() {
        return CycleReservedDate;
    }

    public void setCycleReservedDate(Date cycleReservedDate) {
        CycleReservedDate = cycleReservedDate;
    }

    public Date getCycleRentalPlacedDate() {
        return CycleRentalPlacedDate;
    }

    public void setCycleRentalPlacedDate(Date cycleRentalPlacedDate) {
        CycleRentalPlacedDate = cycleRentalPlacedDate;
    }

    public int getCycleRentalSlotID() {
        return CycleRentalSlotID;
    }

    public void setCycleRentalSlotID(int cycleRentalSlotID) {
        CycleRentalSlotID = cycleRentalSlotID;
    }
}
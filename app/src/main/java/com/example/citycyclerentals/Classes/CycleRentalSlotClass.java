package com.example.citycyclerentals.Classes;

public class CycleRentalSlotClass {
    private int CycleRentalSlotID;
    private String CycleRentalSlot;

    public CycleRentalSlotClass() {}

    public CycleRentalSlotClass(int cycleRentalSlotID, String cycleRentalSlot) {
        CycleRentalSlotID = cycleRentalSlotID;
        CycleRentalSlot = cycleRentalSlot;
    }

    public CycleRentalSlotClass(String cycleRentalSlot) {
        CycleRentalSlot = cycleRentalSlot;
    }

    public int getCycleRentalSlotID() {
        return CycleRentalSlotID;
    }

    public void setCycleRentalSlotID(int cycleRentalSlotID) {
        CycleRentalSlotID = cycleRentalSlotID;
    }

    public String getCycleRentalSlot() {
        return CycleRentalSlot;
    }

    public void setCycleRentalSlot(String cycleRentalSlot) {
        CycleRentalSlot = cycleRentalSlot;
    }
}
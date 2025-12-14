package com.example.citycyclerentals.Classes;

public class CycleDetailsClass {
    private int CycleDetailID;
    private String CycleDetail;

    public CycleDetailsClass () {}

    public CycleDetailsClass(int cycleDetailID, String cycleDetail) {
        CycleDetailID = cycleDetailID;
        CycleDetail = cycleDetail;
    }

    public CycleDetailsClass(String cycleDetail) {
        CycleDetail = cycleDetail;
    }

    public int getCycleDetailID() {
        return CycleDetailID;
    }

    public void setCycleDetailID(int cycleDetailID) {
        CycleDetailID = cycleDetailID;
    }

    public String getCycleDetail() {
        return CycleDetail;
    }

    public void setCycleDetail(String cycleDetail) {
        CycleDetail = cycleDetail;
    }
}
package com.example.citycyclerentals.Classes;

import android.widget.EditText;

public class CycleDetailsFieldsClass {
    private EditText CycleDetail;

    public CycleDetailsFieldsClass(EditText cycleDetail) {
        CycleDetail = cycleDetail;
    }

    public EditText getCycleDetail() {
        return CycleDetail;
    }

    public void setCycleDetail(EditText cycleDetail) {
        CycleDetail = cycleDetail;
    }
}
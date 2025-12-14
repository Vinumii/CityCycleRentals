package com.example.citycyclerentals.CustomerInterfaces;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.DatePicker;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.citycyclerentals.Classes.CycleClass;
import com.example.citycyclerentals.DatabasePackage.DatabaseHelper;
import com.example.citycyclerentals.R;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.imageview.ShapeableImageView;

import java.util.Calendar;

public class CycleRentingDatePickActivity extends AppCompatActivity {
    DatePicker CycleReservingDatePick;
    TextView CyclePrice, CycleName;
    ShapeableImageView CycleImage;
    DatabaseHelper databaseHelper;
    int CycleID, UserID;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_cycle_renting_date_pick);

        databaseHelper = new DatabaseHelper(this);
        databaseHelper.OpenDB();

        Intent intent = getIntent();
        CycleID = intent.getIntExtra("CycleID", -1);
        UserID = intent.getIntExtra("UserID", -1);
        CycleReservingDatePick = (DatePicker) findViewById(R.id.CycleDatePickInputLayoutDatePick);
        Calendar calendar = Calendar.getInstance();
        long today = calendar.getTimeInMillis();
        CycleReservingDatePick.setMinDate(today);

        CycleName = findViewById(R.id.cycle_name_customer_date_pick);
        CyclePrice = findViewById(R.id.cycle_reserving_price_customer_date_pick);
        CycleImage = findViewById(R.id.cycle_image_customer_date_pick);
        setupCycleDetails();

        MaterialButton addCycleTypeButton = (MaterialButton) findViewById(R.id.date_pick_for_cycle_button);
        addCycleTypeButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                PassDatePick();
            }
        });

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }

    private void setupCycleDetails() {
        try {
            CycleClass spaSpotClass = databaseHelper.getCycleDetails(CycleID);
            if (spaSpotClass != null) {
                CycleImage.setImageBitmap(spaSpotClass.getCycleImage());
                CycleName.setText(spaSpotClass.getCycleName());
                CyclePrice.setText(String.valueOf(spaSpotClass.getCyclePrice()));
            } else {
                Toast.makeText(this, "Error showing details", Toast.LENGTH_SHORT).show();
            }
        } catch (Exception c) {
            c.printStackTrace();
        }
    }

    private void PassDatePick() {
        // Get the selected day, month, and year from the DatePicker
        int day = CycleReservingDatePick.getDayOfMonth();
        int month = CycleReservingDatePick.getMonth(); // Note: Month is 0-indexed, so January = 0
        int year = CycleReservingDatePick.getYear();

        // Format the selected date as a string (e.g., "DD/MM/YYYY")
        String pickedDate = String.format("%04d-%02d-%02d", year, month + 1, day);

        // Pass the selected date to the next activity
        Intent intent = new Intent(CycleRentingDatePickActivity.this, CycleRentingActivity.class);
        intent.putExtra("CycleID", CycleID);
        intent.putExtra("UserID", UserID);
        intent.putExtra("Selected_Date", pickedDate);

        // Start the next activity
        startActivity(intent);
    }
}
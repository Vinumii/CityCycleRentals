package com.example.citycyclerentals.AdminInterfaces;

import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.citycyclerentals.DatabasePackage.DatabaseHelper;
import com.example.citycyclerentals.MainInterfaces.LoginActivity;
import com.example.citycyclerentals.R;

public class AdminMainActivity extends AppCompatActivity {
    private DatabaseHelper databaseHelper;
    CardView CardViewManageCycleRentals, CardViewManageRentalStations, CardViewManageCycles, CardViewManageCycleRentalSlots, CardViewManagePromotions, CardViewLogout;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_admin_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        databaseHelper = new DatabaseHelper(this);
        databaseHelper.OpenDB();
        CardViewManageCycleRentals = findViewById(R.id.admin_manage_cycle_rentals);
        CardViewManageRentalStations = findViewById(R.id.admin_manage_rental_stations);
        CardViewManageCycles = findViewById(R.id.admin_manage_cycles);
        CardViewManageCycleRentalSlots = findViewById(R.id.admin_manage_cycle_rental_slots);
        CardViewManagePromotions = findViewById(R.id.admin_manage_promotion);
        CardViewLogout = findViewById(R.id.admin_logout);

        CardViewManageCycleRentals.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(AdminMainActivity.this, ManageCycleRentalsActivity.class);
                startActivity(intent);
            }
        });

        CardViewManageRentalStations.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(AdminMainActivity.this, ManageRentalStationsActivity.class);
                startActivity(intent);
            }
        });

        CardViewManagePromotions.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(AdminMainActivity.this, ManagePromotionsActivity.class);
                startActivity(intent);
            }
        });

        CardViewLogout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(AdminMainActivity.this, LoginActivity.class);
                intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                startActivity(intent);
                finish(); // Finish current activity to prevent returning to it
            }
        });

        // Refresh the state of CardViewManageCycles and CardViewManageCycleRentalSlots
        refreshCardViewStates();
    }

    @Override
    protected void onResume() {
        super.onResume();
        // Refresh the state of CardViewManageCycles and CardViewManageCycleRentalSlots when the activity resumes
        refreshCardViewStates();
    }

    private void refreshCardViewStates() {
        // Refresh the state of CardViewManageCycles
        boolean isThereAtLeastOneRentalStationAdded = databaseHelper.isAtLeastOneRentalStationAdded();
        if (isThereAtLeastOneRentalStationAdded) {
            CardViewManageCycles.setEnabled(true);
            CardViewManageCycles.setBackgroundTintList(ColorStateList.valueOf(Color.parseColor("#ffffff"))); // Default color
            CardViewManageCycles.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    Intent intent = new Intent(AdminMainActivity.this, ManageCyclesActivity.class);
                    startActivity(intent);
                }
            });
        } else {
            CardViewManageCycles.setBackgroundTintList(ColorStateList.valueOf(Color.parseColor("#006400"))); // Dark green color
            CardViewManageCycles.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    Toast.makeText(AdminMainActivity.this, "You have Not Added a Single Rental Station!", Toast.LENGTH_SHORT).show();
                }
            });
        }

        // Refresh the state of CardViewManageCycleRentalSlots
        boolean isRentalSlotAdded = databaseHelper.isCycleRentalSlotAlreadyAdded();
        if (isRentalSlotAdded) {
            CardViewManageCycleRentalSlots.setBackgroundTintList(ColorStateList.valueOf(Color.parseColor("#006400"))); // Dark green color
            CardViewManageCycleRentalSlots.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    Toast.makeText(AdminMainActivity.this, "The added one is sufficient!", Toast.LENGTH_SHORT).show();
                }
            });
        } else {
            CardViewManageCycleRentalSlots.setEnabled(true);
            CardViewManageCycleRentalSlots.setBackgroundTintList(ColorStateList.valueOf(Color.parseColor("#ffffff"))); // Default color
            CardViewManageCycleRentalSlots.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    Intent intent = new Intent(AdminMainActivity.this, AddCycleRentalSlotActivity.class);
                    startActivity(intent);
                }
            });
        }
    }

    @Override
    public void onBackPressed() {
        // Do nothing to disable the back button
    }
}
package com.example.citycyclerentals.AdminInterfaces;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.citycyclerentals.Classes.*;
import com.example.citycyclerentals.CustomerInterfaces.CycleRentingDatePickActivity;
import com.example.citycyclerentals.DatabasePackage.DatabaseHelper;
import com.example.citycyclerentals.R;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.imageview.ShapeableImageView;

import java.util.List;

public class CycleDetailsActivity extends AppCompatActivity {

    TextView CycleName, CycleType, CycleDescription, CyclePrice, RentalStation;
    ShapeableImageView CycleImage;
    MaterialButton RentCycle;
    RecyclerView CycleDetailsRecycler;
    int CycleID, UserID;
    boolean AdminEntry = false;
    CardView CycleDetailsCard;
    private DatabaseHelper databaseHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_cycle_details);

        databaseHelper = new DatabaseHelper(this);
        databaseHelper.OpenDB();

        Intent intent = getIntent();
        CycleID = intent.getIntExtra("CycleID", -1);
        UserID = intent.getIntExtra("UserID", -1);
        AdminEntry = intent.getBooleanExtra("AdminEntry", false);

        Log.d("CycleDetailsActivity", "AdminEntry: " + AdminEntry);

        // Initialize views
        CycleDetailsCard = findViewById(R.id.cycle_details_card);
        CycleName = findViewById(R.id.cycle_name_admin_details);
        CycleType = findViewById(R.id.cycle_type_admin_details);
        RentalStation = findViewById(R.id.rental_station_admin_details);
        CycleDescription = findViewById(R.id.cycle_description_admin_details);
        CyclePrice = findViewById(R.id.cycle_price_admin_details);
        CycleImage = findViewById(R.id.cycle_image_admin_details);
        CycleDetailsRecycler = findViewById(R.id.cycle_details_details_list);
        RentCycle = findViewById(R.id.rent_cycle_button);

        // Set LayoutManager BEFORE calling setup methods
        CycleDetailsRecycler.setLayoutManager(new LinearLayoutManager(this));

        handleAdminEntry(); // Check and hide the button if AdminEntry is true

        // Setup RecyclerView content
        SetupCycleDetails();
        SetupCycleDetailsDetails();

        // RentCycle button click listener
        RentCycle.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(CycleDetailsActivity.this, CycleRentingDatePickActivity.class);
                intent.putExtra("UserID", UserID);
                intent.putExtra("CycleID", CycleID);
                startActivity(intent);
            }
        });

        FrameLayout frameLayout = findViewById(R.id.main);
        FrameLayout.LayoutParams params = (FrameLayout.LayoutParams) frameLayout.getLayoutParams();
        params.bottomMargin = getResources().getDimensionPixelSize(R.dimen.margin_bottom_for_recycler_views);
        frameLayout.setLayoutParams(params);
    }

    private void handleAdminEntry() {
        if (AdminEntry) {
            RentCycle.setVisibility(View.GONE);
            Log.d("CycleDetailsActivity", "RentCycle Visibility: " + (RentCycle.getVisibility() == View.GONE));
        }
    }

    private void SetupCycleDetails() {
        try {
            CycleClass cycleClass = databaseHelper.getCycleDetails(CycleID);
            if (cycleClass != null) {
                CycleImage.setImageBitmap(cycleClass.getCycleImage());
                CycleName.setText(cycleClass.getCycleName());
                CycleType.setText(cycleClass.getCycleType());
                RentalStation.setText(databaseHelper.getRentalStation(cycleClass.getRentalStationID()));
                String rentalStation = databaseHelper.getRentalStation(cycleClass.getRentalStationID());
                RentalStation.setText(rentalStation);
                CycleDescription.setText(cycleClass.getCycleDescription());
                CyclePrice.setText(String.valueOf(cycleClass.getCyclePrice()));
            } else {
                Toast.makeText(this, "Error showing details", Toast.LENGTH_SHORT).show();
            }
        } catch (Exception c) {
            c.printStackTrace();
        }
    }

    private void adjustRecyclerViewHeight(final RecyclerView recyclerView) {
        recyclerView.post(new Runnable() {
            @Override
            public void run() {
                RecyclerView.Adapter adapter = recyclerView.getAdapter();
                if (adapter == null) return;

                int totalHeight = 0;
                int itemCount = adapter.getItemCount();

                for (int i = 0; i < itemCount; i++) {
                    RecyclerView.ViewHolder holder = adapter.createViewHolder(recyclerView, adapter.getItemViewType(i));
                    adapter.onBindViewHolder(holder, i);

                    View itemView = holder.itemView;
                    itemView.measure(
                            View.MeasureSpec.makeMeasureSpec(recyclerView.getWidth(), View.MeasureSpec.EXACTLY),
                            View.MeasureSpec.makeMeasureSpec(0, View.MeasureSpec.UNSPECIFIED)
                    );

                    totalHeight += itemView.getMeasuredHeight();
                }

                ViewGroup.LayoutParams params = recyclerView.getLayoutParams();
                params.height = totalHeight;
                recyclerView.setLayoutParams(params);
            }
        });
    }

    private void SetupCycleDetailsDetails() {
        List<CycleDetailsClass> cycleDetailsClassList = databaseHelper.getCycleDetailsDetails(CycleID);
        if (!cycleDetailsClassList.isEmpty()) {
            CycleDetailsViewAdapter cycleDetailsViewAdapter = new CycleDetailsViewAdapter(cycleDetailsClassList);
            CycleDetailsRecycler.setAdapter(cycleDetailsViewAdapter);

            // Wait for RecyclerView layout and then adjust height dynamically
            CycleDetailsRecycler.post(new Runnable() {
                @Override
                public void run() {
                    adjustRecyclerViewHeight(CycleDetailsRecycler);
                }
            });

        } else {
            Toast.makeText(this, "No cycle details found", Toast.LENGTH_SHORT).show();
        }
    }
}
package com.example.citycyclerentals.CustomerInterfaces;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.GridLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.citycyclerentals.Classes.CycleRentalClass;
import com.example.citycyclerentals.Classes.CycleClass;
import com.example.citycyclerentals.Classes.CycleRentalSlotClass;
import com.example.citycyclerentals.DatabasePackage.DatabaseHelper;
import com.example.citycyclerentals.R;
import com.google.android.material.imageview.ShapeableImageView;
import com.google.android.material.textfield.TextInputEditText;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class CycleRentingActivity extends AppCompatActivity {
    GridLayout gridLayout;
    TextInputEditText dateEditText;
    Button confirmButton;
    TextView CycleReservingPrice, CycleName, AllSlotsBookedMessage;
    ShapeableImageView CycleImage;
    Button selectedButton = null; // To track the selected rental slot
    private String selectedDate; // Date passed from the previous activity
    private String selectedRentalSlot; // To store the selected rental slot
    private DatabaseHelper databaseHelper; // Database helper instance
    int UserID, CycleID;
    private List<Button> rentalSlotButtons; // List to store all rental slot buttons

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_cycle_renting);

        databaseHelper = new DatabaseHelper(this);
        databaseHelper.OpenDB();

        Intent intent = getIntent();
        CycleID = intent.getIntExtra("CycleID", -1);
        UserID = intent.getIntExtra("UserID", -1);
        selectedDate = intent.getStringExtra("Selected_Date");

        gridLayout = findViewById(R.id.grid_view_cycle_rental_slot);
        dateEditText = findViewById(R.id.cycle_reserving_date_pick_edit_text_field_reserving);
        confirmButton = findViewById(R.id.date_pick_for_cycle_button_reserving);
        CycleName = findViewById(R.id.cycle_name_customer_date_pick_reserving);
        CycleReservingPrice = findViewById(R.id.cycle_reserving_price_customer_date_pick_reserving);
        CycleImage = findViewById(R.id.cycle_image_customer_date_pick_reserving);
        AllSlotsBookedMessage = findViewById(R.id.cycle_all_booked_message);
        setupCycleDetails();
        // Initialize DatabaseHelper

        // Get the selected date from the previous activity

        // Display the selected date as read-only
        if (selectedDate != null) {
            dateEditText.setText(selectedDate);
            dateEditText.setEnabled(false); // Make it read-only
        }

        // Populate the GridLayout with rental slots
        populateRentalSlots();
        highlightBookedRentalSlots();
        checkAllSlotsBookedMessage();

        // Handle the rental confirmation
        confirmButton.setOnClickListener(v -> {
            if (selectedRentalSlot == null) {
                Toast.makeText(this, "Please select a rental slot", Toast.LENGTH_SHORT).show();
            } else {
                // Proceed with the rental process
                processRental();
            }
        });
    }

    private void setupCycleDetails() {
        try {
            CycleClass cycleClass = databaseHelper.getCycleDetails(CycleID);
            if (cycleClass != null) {
                CycleImage.setImageBitmap(cycleClass.getCycleImage());
                CycleName.setText(cycleClass.getCycleName());
                CycleReservingPrice.setText(String.valueOf(cycleClass.getCyclePrice()));
            } else {
                Toast.makeText(this, "Error showing details", Toast.LENGTH_SHORT).show();
            }
        } catch (Exception c) {
            c.printStackTrace();
        }
    }

    private void populateRentalSlots() {
        rentalSlotButtons = new ArrayList<>(); // Initialize the list

        List<CycleRentalSlotClass> rentalSlots = databaseHelper.getAllCycleRentalSlots(); // Fetch from DB

        for (CycleRentalSlotClass rentalSlot : rentalSlots) {
            Button button = new Button(this);
            button.setText(rentalSlot.getCycleRentalSlot().toString());
            button.setTag(rentalSlot.getCycleRentalSlotID()); // Store CycleRentalSlotID in the tag

            button.setOnClickListener(v -> {
                // Deselect the previous button
                if (selectedButton != null) {
                    selectedButton.setBackgroundColor(Color.GREEN);
                }
                // Select the current button
                selectedButton = button;
                selectedButton.setBackgroundColor(getResources().getColor(android.R.color.holo_blue_light));
                selectedRentalSlot = rentalSlot.getCycleRentalSlot(); // Update selected rental slot
            });

            // Add the button to the GridLayout
            GridLayout.LayoutParams params = new GridLayout.LayoutParams();
            params.width = 0;
            params.height = GridLayout.LayoutParams.WRAP_CONTENT;
            params.columnSpec = GridLayout.spec(GridLayout.UNDEFINED, 1, 1f);
            params.rowSpec = GridLayout.spec(GridLayout.UNDEFINED);
            button.setLayoutParams(params);
            gridLayout.addView(button);

            // Add the button to the list
            rentalSlotButtons.add(button);
        }
    }

    private void highlightBookedRentalSlots() {
        // Get the selected date and CycleID
        String selectedDate = this.selectedDate; // Ensure this is in "yyyy-MM-dd" format
        int cycleID = this.CycleID;

        // Fetch booked rental slots from the database
        List<Integer> bookedRentalSlots = databaseHelper.getBookedRentalSlotsCycle(selectedDate, cycleID);

        // Get the current date and rental


        // Iterate through all rental slot buttons
        for (Button rentalSlotButton : rentalSlotButtons) {
            int rentalSlotID = (int) rentalSlotButton.getTag(); // Assuming tag contains the CycleRentalSlotID
            String rentalSlotRental = databaseHelper.getRentalForSlotCycle(rentalSlotID); // Fetch the rental for the rental slot from the database (e.g., "HH:mm")

            if (bookedRentalSlots.contains(rentalSlotID)) {
                // If the rental slot is booked, highlight it in red
                rentalSlotButton.setEnabled(false);
                rentalSlotButton.setBackgroundColor(Color.RED);
            } else {
                // For other dates, ensure the rental slot is enabled and highlight it in green
                rentalSlotButton.setEnabled(true);
                rentalSlotButton.setBackgroundColor(Color.GREEN);
            }
        }
    }

    private void checkAllSlotsBookedMessage() {
        // Get the selected date and CycleID
        String selectedDate = this.selectedDate; // Ensure this is in "yyyy-MM-dd" format
        int cycleID = this.CycleID;

        // Fetch booked rental slots from the database
        List<Integer> bookedRentalSlots = databaseHelper.getBookedRentalSlotsCycle(selectedDate, cycleID);

        // Get all rental slot IDs for the selected cycle
        List<Integer> allRentalSlotIDs = databaseHelper.getAllRentalSlotsCycle();

        // Check if all rental slots are booked
        boolean allSlotsBooked = true;
        for (int rentalSlotID : allRentalSlotIDs) {
            if (!bookedRentalSlots.contains(rentalSlotID)) {
                allSlotsBooked = false;
                break;
            }
        }

        // Display or hide the "All slots booked" message based on availability
        if (allSlotsBooked) {
            AllSlotsBookedMessage.setVisibility(View.VISIBLE);
        } else {
            AllSlotsBookedMessage.setVisibility(View.GONE);
        }
    }

    private void processRental() {
        // Ensure the date format matches your database schema
        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");

        // Validate the date string
        Date reservedDate;
        try {
            reservedDate = dateFormat.parse(selectedDate); // Convert the string to a Date object
        } catch (ParseException e) {
            Toast.makeText(this, "Invalid date format. Please try again.", Toast.LENGTH_SHORT).show();
            return;
        }

        // Create a CycleRentalClass object
        CycleRentalClass cycleRentalClass = new CycleRentalClass();
        cycleRentalClass.setUserID(UserID); // Set UserID
        cycleRentalClass.setCycleID(CycleID); // Set CycleID
        cycleRentalClass.setCycleReservedDate(reservedDate); // Set Date
        cycleRentalClass.setCycleRentalSlotID((int) selectedButton.getTag());

        // Debugging Logs (Optional)
        System.out.println("Rental Details: " + cycleRentalClass);

        // Add rental to the database
        if (databaseHelper.addCycleRental(cycleRentalClass)) {
            Toast.makeText(this, "Rental confirmed for " + selectedDate, Toast.LENGTH_LONG).show();
            Intent intent = new Intent(CycleRentingActivity.this, CustomerMainActivity.class);
            intent.putExtra("UserID", UserID);
            startActivity(intent);
            finish();
        } else {
            Toast.makeText(this, "Failed to Reserve Cycle", Toast.LENGTH_SHORT).show();
        }
    }
}
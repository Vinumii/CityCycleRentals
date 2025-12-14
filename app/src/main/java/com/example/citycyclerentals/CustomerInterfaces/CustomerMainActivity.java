package com.example.citycyclerentals.CustomerInterfaces;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.citycyclerentals.Classes.UserClass;
import com.example.citycyclerentals.DatabasePackage.DatabaseHelper;
import com.example.citycyclerentals.MainInterfaces.LoginActivity;
import com.example.citycyclerentals.R;

public class CustomerMainActivity extends AppCompatActivity {
    TextView CustomerfullNameTextView;
    CardView CardViewCycleRentals, CardViewCycles, CardViewPromotions, CardViewCustomerManageProfile,CardViewLogout;
    int UserID;
    DatabaseHelper databaseHelper;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_customer_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        Intent intent = getIntent();
        UserID = intent.getIntExtra("UserID", 0);
        Bundle bundle = new Bundle();
        bundle.putInt("UserID", UserID);

        CustomerfullNameTextView = findViewById(R.id.title_view_customer_full_name);
        CardViewCycleRentals = findViewById(R.id.customer_manage_cycle_rentals);
        CardViewCycles = findViewById(R.id.customer_manage_cycles);
        CardViewPromotions = findViewById(R.id.customer_manage_promotion);
        CardViewCustomerManageProfile = findViewById(R.id.customer_manage_profile);
        CardViewLogout = findViewById(R.id.customer_logout);

        databaseHelper = new DatabaseHelper(this);
        databaseHelper.OpenDB();

        setUpDetails();

        CardViewCycleRentals.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(CustomerMainActivity.this, CycleRentalsActivity.class);
                intent.putExtra("UserID", UserID);
                startActivity(intent);
            }
        });

        CardViewCycles.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(CustomerMainActivity.this, SearchCycleActivity.class);
                intent.putExtra("UserID", UserID);
                startActivity(intent);
            }
        });

        CardViewPromotions.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(CustomerMainActivity.this, PromotionsActivity.class);
                intent.putExtra("UserID", UserID);
                startActivity(intent);
            }
        });

        CardViewCustomerManageProfile.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(CustomerMainActivity.this, CustomerProfileActivity.class);
                intent.putExtra("UserID", UserID);
                startActivity(intent);
            }
        });

        CardViewLogout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(CustomerMainActivity.this, LoginActivity.class);
                intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                startActivity(intent);
                finish(); // Finish current activity to prevent returning to it
            }
        });
    }

    private void setUpDetails() {
        UserClass userClass = databaseHelper.getUserLogged(UserID);
        CustomerfullNameTextView.setText("Welcome "+userClass.getUserFullName());
    }

    @Override
    public void onBackPressed() {
    }
}
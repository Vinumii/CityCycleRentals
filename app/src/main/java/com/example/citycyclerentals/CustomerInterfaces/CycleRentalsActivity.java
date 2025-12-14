package com.example.citycyclerentals.CustomerInterfaces;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.citycyclerentals.Classes.BottomMarginDecoration;
import com.example.citycyclerentals.Classes.CycleRentalClass;
import com.example.citycyclerentals.DatabasePackage.DatabaseHelper;
import com.example.citycyclerentals.R;

import java.util.List;

public class CycleRentalsActivity extends AppCompatActivity {
    private RecyclerView recyclerView;
    private DatabaseHelper databaseHelper;
    int UserID;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_cycle_rentals);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        Intent intent = getIntent();
        UserID = intent.getIntExtra("UserID", 0);
        Bundle bundle = new Bundle();
        bundle.putInt("UserID", UserID);

        databaseHelper = new DatabaseHelper(this);
        databaseHelper.OpenDB();

        recyclerView = findViewById(R.id.manage_cycle_list_customer);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        int bottomMarginInPixels = getResources().getDimensionPixelSize(R.dimen.margin_bottom_for_recycler_views);
        recyclerView.addItemDecoration(new BottomMarginDecoration(bottomMarginInPixels));

        setupRecyclerView();
    }

    private void setupRecyclerView() {
        List<CycleRentalClass> cycleRentalClassList = databaseHelper.getAllCycleRentalsForUser(UserID);
        if (!cycleRentalClassList.isEmpty()) {
            CycleRentalsAdapter cycleRentalsAdapter = new CycleRentalsAdapter(cycleRentalClassList, databaseHelper, this);
            recyclerView.setAdapter(cycleRentalsAdapter);
        } else {
            Toast.makeText(this, "You have not done a cycle rental", Toast.LENGTH_SHORT).show();
        }
    }
}
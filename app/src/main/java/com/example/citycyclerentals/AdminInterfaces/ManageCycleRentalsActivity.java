package com.example.citycyclerentals.AdminInterfaces;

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

public class ManageCycleRentalsActivity extends AppCompatActivity {
    private RecyclerView recyclerView;
    private DatabaseHelper databaseHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_manage_cycle_rentals);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        databaseHelper = new DatabaseHelper(this);
        databaseHelper.OpenDB();

        recyclerView = findViewById(R.id.manage_cycle_list);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        int bottomMarginInPixels = getResources().getDimensionPixelSize(R.dimen.margin_bottom_for_recycler_views);
        recyclerView.addItemDecoration(new BottomMarginDecoration(bottomMarginInPixels));

        setupRecyclerView();
    }

    private void setupRecyclerView() {
        List<CycleRentalClass> cycleRentalClassList = databaseHelper.getAllCycleRentals();
        if (!cycleRentalClassList.isEmpty()) {
            ManageCycleRentalsAdapter manageCycleRentalsAdapter = new ManageCycleRentalsAdapter(cycleRentalClassList, databaseHelper, this);
            recyclerView.setAdapter(manageCycleRentalsAdapter);
        } else {
            Toast.makeText(this, "No Cycle Rentals yet", Toast.LENGTH_SHORT).show();
        }
    }
}
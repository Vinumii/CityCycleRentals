package com.example.citycyclerentals.AdminInterfaces;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.SearchView;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.citycyclerentals.Classes.BottomMarginDecoration;
import com.example.citycyclerentals.Classes.CycleClass;
import com.example.citycyclerentals.DatabasePackage.DatabaseHelper;
import com.example.citycyclerentals.R;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.util.ArrayList;
import java.util.List;

public class ManageCyclesActivity extends AppCompatActivity {
    private ManageCyclesAdapter adapter;
    private List<CycleClass> cycleClassList;
    private DatabaseHelper databaseHelper;
    private RecyclerView recyclerView;
    private SearchView searchBar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_manage_cycles);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        databaseHelper = new DatabaseHelper(this);
        databaseHelper.OpenDB();

        searchBar = findViewById(R.id.search_cycle_bar_admin);
        FloatingActionButton fab_add_cycle = findViewById(R.id.fab_add_cycle);

        recyclerView = findViewById(R.id.cycle_list_admin);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        int bottomMarginInPixels = getResources().getDimensionPixelSize(R.dimen.margin_bottom_for_recycler_views);
        recyclerView.addItemDecoration(new BottomMarginDecoration(bottomMarginInPixels));

        SetupCycles();

        // Initialize search functionality
        searchBar.setQuery("", false);
        searchBar.clearFocus();

        // Add new cycle FAB click listener
        fab_add_cycle.setOnClickListener(v -> {
            Intent intent = new Intent(ManageCyclesActivity.this, AddCycleActivity.class);
            startActivity(intent);
        });

        // Search view listener
        searchBar.setOnQueryTextListener(new SearchView.OnQueryTextListener() {
            @Override
            public boolean onQueryTextSubmit(String query) {
                return false;
            }

            @Override
            public boolean onQueryTextChange(String newText) {
                FilterCycle(newText);
                return true;
            }
        });
    }

    private void FilterCycle(String query) {
        List<CycleClass> filteredList = new ArrayList<>();

        for (CycleClass cycleClass : cycleClassList) {
            if (cycleClass.getCycleName().toLowerCase().contains(query.toLowerCase()) ||
                    cycleClass.getCycleDescription().toLowerCase().contains(query.toLowerCase()) ||
                    cycleClass.getCycleType().toLowerCase().contains(query.toLowerCase())) {
                filteredList.add(cycleClass);
            }
        }

        if (filteredList.isEmpty()) {
            Toast.makeText(this, "No Cycles Found", Toast.LENGTH_SHORT).show();
        }
        adapter.setSearchedCycleListAdmin(filteredList);
        adapter.notifyDataSetChanged();
    }

    private void SetupCycles() {
        cycleClassList = databaseHelper.get_cycles_for_admin();
        if (cycleClassList.size() > 0) {
            adapter = new ManageCyclesAdapter(cycleClassList, this, databaseHelper);
            recyclerView.setAdapter(adapter);
        } else {
            Toast.makeText(this, "No Cycles Found", Toast.LENGTH_SHORT).show();
        }
    }

    @Override
    protected void onResume() {
        super.onResume();
        // Refresh data when returning to the activity
        SetupCycles();
    }
}
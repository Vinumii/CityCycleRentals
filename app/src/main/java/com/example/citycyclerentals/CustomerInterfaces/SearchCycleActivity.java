package com.example.citycyclerentals.CustomerInterfaces;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.util.Log;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.SearchView;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.citycyclerentals.Classes.BottomMarginDecoration;
import com.example.citycyclerentals.Classes.CycleClass;
import com.example.citycyclerentals.Classes.RentalStationClass;
import com.example.citycyclerentals.DatabasePackage.DatabaseHelper;
import com.example.citycyclerentals.R;
import com.google.android.material.chip.ChipGroup;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class SearchCycleActivity extends AppCompatActivity {
    private SearchCycleAdapter adapter;
    private List<CycleClass> cycleClassList;
    private DatabaseHelper databaseHelper;
    private RecyclerView recyclerView;
    private SearchView searchBar;
    int UserID;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_search_cycle);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        Intent intent = getIntent();
        UserID = intent.getIntExtra("UserID", -1);

        databaseHelper = new DatabaseHelper(this);
        databaseHelper.OpenDB();

        searchBar = findViewById(R.id.search_cycle_bar);
        recyclerView = findViewById(R.id.cycle_list);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        int bottomMarginInPixels = getResources().getDimensionPixelSize(R.dimen.margin_bottom_for_recycler_views);
        recyclerView.addItemDecoration(new BottomMarginDecoration(bottomMarginInPixels));

        SetupCycles();

        searchBar.setQuery("", false);
        searchBar.clearFocus();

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

        // Simplified filtering - only search query remains
        for (CycleClass cycleClass : cycleClassList) {
            boolean matchesName = cycleClass.getCycleName().toLowerCase().contains(query.toLowerCase());
            boolean matchesDescription = cycleClass.getCycleDescription().toLowerCase().contains(query.toLowerCase());
            boolean matchesType = cycleClass.getCycleType().toLowerCase().contains(query.toLowerCase());

            if (matchesName || matchesDescription || matchesType) {
                filteredList.add(cycleClass);
            }
        }

        if (filteredList.isEmpty()) {
            Toast.makeText(this, "No Cycles Found", Toast.LENGTH_SHORT).show();
            recyclerView.setVisibility(View.GONE);
        } else {
            recyclerView.setVisibility(View.VISIBLE);
            adapter.setSearchedCycleList(filteredList);
            adapter.notifyDataSetChanged();
        }
    }

    private void SetupCycles() {
        cycleClassList = databaseHelper.get_cycles_for_admin();
        if (cycleClassList.size() > 0) {
            adapter = new SearchCycleAdapter(cycleClassList, this, databaseHelper, UserID);
            recyclerView.setAdapter(adapter);
        } else {
            Toast.makeText(this, "No Cycles Found", Toast.LENGTH_SHORT).show();
        }
    }
}
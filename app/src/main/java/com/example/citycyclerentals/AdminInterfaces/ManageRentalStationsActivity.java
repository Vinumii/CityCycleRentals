package com.example.citycyclerentals.AdminInterfaces;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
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
import com.example.citycyclerentals.Classes.RentalStationClass;
import com.example.citycyclerentals.DatabasePackage.DatabaseHelper;
import com.example.citycyclerentals.R;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.util.ArrayList;
import java.util.List;

public class ManageRentalStationsActivity extends AppCompatActivity {
    private ManageRentalStationsAdapter adapter;
    private List<RentalStationClass> rentalStationClassList;
    private DatabaseHelper databaseHelper;
    private RecyclerView recyclerView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_manage_rental_stations);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        databaseHelper= new DatabaseHelper(this);
        databaseHelper.OpenDB();

        SearchView searchBar = (SearchView) findViewById(R.id.search_rental_stations_bar_admin);
        FloatingActionButton fab_add_rental_station = findViewById(R.id.fab_add_rental_station);
        recyclerView = findViewById(R.id.rental_station_list_admin);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        int bottomMarginInPixels = getResources().getDimensionPixelSize(R.dimen.margin_bottom_for_recycler_views);
        recyclerView.addItemDecoration(new BottomMarginDecoration(bottomMarginInPixels));

        SetupRentalStations();

        fab_add_rental_station.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(ManageRentalStationsActivity.this, AddRentalStationActivity.class);
                startActivity(intent);
            }
        });

        searchBar.setOnQueryTextListener(new SearchView.OnQueryTextListener() {
            @Override
            public boolean onQueryTextSubmit(String query) {
                FilterRentalStation(query);
                return true;
            }

            @Override
            public boolean onQueryTextChange(String newText) {
                FilterRentalStation(newText);
                return true;
            }
        });
    }

    private void FilterRentalStation(String query) {
        List<RentalStationClass> filteredList = new ArrayList<>();

        for (RentalStationClass rentalStationClass : rentalStationClassList) {
            boolean matchesName = rentalStationClass.getRentalStation().toLowerCase().contains(query.toLowerCase());

            if (matchesName) {
                filteredList.add(rentalStationClass);
            }
        }

        if (filteredList.isEmpty()) {
            Log.d("FilterRentalStation", "No RentalStations Found");
            Toast.makeText(this, "No RentalStations Found", Toast.LENGTH_SHORT).show();
            recyclerView.setVisibility(View.GONE);
        } else {
            recyclerView.setVisibility(View.VISIBLE);
            adapter.setSearchedRentalStationListAdmin(filteredList);
            adapter.notifyDataSetChanged();
        }
    }

    private void SetupRentalStations(){
        rentalStationClassList = databaseHelper.get_rental_stations_for_admin();
        if(!rentalStationClassList.isEmpty()){
            adapter = new ManageRentalStationsAdapter(rentalStationClassList,this,databaseHelper);
            recyclerView.setAdapter(adapter);
        }else {
            Toast.makeText(ManageRentalStationsActivity.this, "No Rental Stations Found", Toast.LENGTH_SHORT).show();
        }
    }
}
package com.example.citycyclerentals.AdminInterfaces;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.TextView;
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
import com.example.citycyclerentals.Classes.PromotionClass;
import com.example.citycyclerentals.DatabasePackage.DatabaseHelper;
import com.example.citycyclerentals.R;
import com.google.android.material.chip.ChipGroup;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.util.ArrayList;
import java.util.List;

public class ManagePromotionsActivity extends AppCompatActivity {
    private ManagePromotionsAdapter adapter;
    private List<PromotionClass> promotionClassList;
    private DatabaseHelper databaseHelper;
    private RecyclerView recyclerView;
    private ChipGroup chipGroup;
    String nowFilter="";
    private TextView promotionHeadingTag;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_manage_promotions);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        databaseHelper= new DatabaseHelper(this);
        databaseHelper.OpenDB();

        SearchView searchBar = (SearchView) findViewById(R.id.search_promotion_bar_admin);
        FloatingActionButton fab_add_promotion = findViewById(R.id.fab_add_promotion);
        chipGroup = findViewById(R.id.chip_group_search_promotion);
        promotionHeadingTag = findViewById(R.id.promotions_heading);
        recyclerView = findViewById(R.id.promotion_list_admin);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        int bottomMarginInPixels = getResources().getDimensionPixelSize(R.dimen.margin_bottom_for_recycler_views);
        recyclerView.addItemDecoration(new BottomMarginDecoration(bottomMarginInPixels));

        SetupPromotions();

        chipGroup.setOnCheckedChangeListener((group, checkedId) -> {
            if (checkedId == R.id.offers) {
                nowFilter = "Offers";
                promotionHeadingTag.setText("Based on your search");
            } else if (checkedId == R.id.attractions) {
                nowFilter = "Discounts";
                promotionHeadingTag.setText("Based on your search");
            } else {
                nowFilter = "";
                promotionHeadingTag.setText("Promotions");
            }
            FilterPromotion(searchBar.getQuery().toString()); // Pass the current query
        });

        fab_add_promotion.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(ManagePromotionsActivity.this, AddPromotionActivity.class);
                startActivity(intent);
            }
        });

        searchBar.setOnQueryTextListener(new SearchView.OnQueryTextListener() {
            @Override
            public boolean onQueryTextSubmit(String query) {
                return false;
            }

            @Override
            public boolean onQueryTextChange(String newText) {
                if(newText.isEmpty()){
                    promotionHeadingTag.setText("Promotions");
                }else{
                    promotionHeadingTag.setText("Based on your search");
                }
                FilterPromotion(newText);
                return true;
            }
        });
    }

    private void FilterPromotion(String query) {
        List<PromotionClass> filteredList = new ArrayList<>();

        for (PromotionClass promotionClass : promotionClassList) {
            boolean matchesQuery = query.isEmpty() ||
                    promotionClass.getPromotionTitle().toLowerCase().contains(query.toLowerCase()) ||
                    promotionClass.getPromotionDescription().toLowerCase().contains(query.toLowerCase()) ||
                    promotionClass.getPromotionType().toLowerCase().contains(query.toLowerCase());

            boolean matchesFilter = nowFilter.isEmpty() ||
                    (nowFilter.equals("Offers") && "Offer".equalsIgnoreCase(promotionClass.getPromotionType())) ||
                    (nowFilter.equals("Discounts") && "Discount".equalsIgnoreCase(promotionClass.getPromotionType()));

            if (matchesQuery && matchesFilter) {
                filteredList.add(promotionClass);
            }
        }

        if (filteredList.isEmpty()) {
            Log.d("FilterPromotion", "No Promotions Found");
            Toast.makeText(this, "No Promotions Found", Toast.LENGTH_SHORT).show();
            recyclerView.setVisibility(View.GONE);
        } else {
            recyclerView.setVisibility(View.VISIBLE);
            adapter.setSearchedPromotionListAdmin(filteredList);
            adapter.notifyDataSetChanged();
        }
    }

    private void SetupPromotions(){
        promotionClassList = databaseHelper.get_promotion_items_for_admin();
        if(!promotionClassList.isEmpty()){
            adapter = new ManagePromotionsAdapter(promotionClassList,this,databaseHelper);
            recyclerView.setAdapter(adapter);
        }else {
            Toast.makeText(this, "No Promotions Found", Toast.LENGTH_SHORT).show();
        }
    }
}
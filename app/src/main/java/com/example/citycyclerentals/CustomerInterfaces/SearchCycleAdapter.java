package com.example.citycyclerentals.CustomerInterfaces;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.citycyclerentals.AdminInterfaces.CycleDetailsActivity;
import com.example.citycyclerentals.Classes.CycleClass;
import com.example.citycyclerentals.DatabasePackage.DatabaseHelper;
import com.example.citycyclerentals.R;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.imageview.ShapeableImageView;
import com.google.android.material.textview.MaterialTextView;

import java.util.List;

public class SearchCycleAdapter extends RecyclerView.Adapter<SearchCycleAdapter.ViewHolder> {
    List<CycleClass> cycleClassList;
    Context context;
    DatabaseHelper databaseHelper;
    int UserID;

    public SearchCycleAdapter(List<CycleClass> cycleClassList, Context context, DatabaseHelper databaseHelper, int userID) {
        this.cycleClassList = cycleClassList;
        this.context = context;
        this.databaseHelper = databaseHelper;
        UserID = userID;
    }

    public void setSearchedCycleList(List<CycleClass> cycleClassList) {
        this.cycleClassList = cycleClassList;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.admin_cycle_item, parent, false);
        ViewHolder viewHolder = new ViewHolder(view);
        return viewHolder;
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        CycleClass cycleClass = cycleClassList.get(position);
        holder.cycleNameSearch.setText(cycleClass.getCycleName());
        holder.cycleDescriptionSearch.setText(cycleClass.getCycleDescription());
        holder.cyclePriceSearch.setText(String.valueOf(cycleClass.getCyclePrice()));
        holder.cycleImage.setImageBitmap(cycleClass.getCycleImage());
        holder.cycleTypeSearch.setText(cycleClass.getCycleType());
        holder.rentalStationSearch.setText(databaseHelper.getRentalStation(cycleClass.getRentalStationID()));
        String rentalStation = databaseHelper.getRentalStation(cycleClass.getRentalStationID());
        holder.rentalStationSearch.setText(rentalStation);
        Animation animation = AnimationUtils.loadAnimation(holder.itemView.getContext(), android.R.anim.slide_in_left);
        holder.itemView.startAnimation(animation);

        holder.itemView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(context, CycleDetailsActivity.class);
                intent.putExtra("CycleID", cycleClass.getCycleID());
                intent.putExtra("UserID", UserID);
                context.startActivity(intent);
            }
        });
    }

    @Override
    public int getItemCount() {
        return cycleClassList.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder{
        private MaterialTextView cycleNameSearch, cycleTypeSearch, rentalStationSearch, cycleDescriptionSearch, cyclePriceSearch;
        private ShapeableImageView cycleImage;
        MaterialButton edit;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            cycleNameSearch = itemView.findViewById(R.id.cycle_name_admin);
            cycleTypeSearch = itemView.findViewById(R.id.cycle_type_admin);
            rentalStationSearch = itemView.findViewById(R.id.rental_station_admin);
            cycleDescriptionSearch = itemView.findViewById(R.id.cycle_description_admin);
            cyclePriceSearch = itemView.findViewById(R.id.cycle_price_admin);
            cycleImage = itemView.findViewById(R.id.cycle_image_admin);
            edit = itemView.findViewById(R.id.edit_cycle);
            edit.setVisibility(View.GONE);
        }
    }
}
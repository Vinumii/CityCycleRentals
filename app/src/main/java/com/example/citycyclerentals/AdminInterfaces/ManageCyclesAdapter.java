package com.example.citycyclerentals.AdminInterfaces;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.citycyclerentals.Classes.CycleClass;
import com.example.citycyclerentals.DatabasePackage.DatabaseHelper;
import com.example.citycyclerentals.R;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.imageview.ShapeableImageView;
import com.google.android.material.textview.MaterialTextView;

import java.util.List;

public class ManageCyclesAdapter extends RecyclerView.Adapter<ManageCyclesAdapter.ViewHolder> {
    private List<CycleClass> cycleClassList;
    private final Context context;
    private final DatabaseHelper databaseHelper;

    public ManageCyclesAdapter(List<CycleClass> cycleClassList, Context context, DatabaseHelper databaseHelper) {
        this.cycleClassList = cycleClassList;
        this.context = context;
        this.databaseHelper = databaseHelper;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.admin_cycle_item,parent,false);
        ViewHolder viewHolder = new ViewHolder(view);
        return viewHolder;
    }

    public void setSearchedCycleListAdmin(List<CycleClass> cycleClassList) {
        this.cycleClassList = cycleClassList;
        notifyDataSetChanged();
    }


    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        CycleClass cycleClass = cycleClassList.get(position);
        holder.CycleImage.setImageBitmap(cycleClass.getCycleImage());
        holder.CycleName.setText(cycleClass.getCycleName());
        holder.CycleType.setText(cycleClass.getCycleType());
        holder.RentalStation.setText(databaseHelper.getRentalStation(cycleClass.getRentalStationID()));
        String rentalStation = databaseHelper.getRentalStation(cycleClass.getRentalStationID());
        holder.RentalStation.setText(rentalStation);
        holder.CycleDescription.setText(cycleClass.getCycleDescription());
        holder.CyclePrice.setText(String.valueOf(cycleClass.getCyclePrice()));

        holder.edit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(context, EditCycleActivity.class);
                intent.putExtra("CycleID",cycleClass.getCycleID());
                context.startActivity(intent);
            }
        });

        holder.itemView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(context, CycleDetailsActivity.class);
                intent.putExtra("CycleID", cycleClass.getCycleID());
                intent.putExtra("AdminEntry", true);
                context.startActivity(intent);
            }
        });
    }

    @Override
    public int getItemCount() {
        return cycleClassList.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder{
        ShapeableImageView CycleImage;
        MaterialTextView CycleName, CycleType, RentalStation, CyclePrice, CycleDescription;
        MaterialButton edit;
        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            CycleImage = itemView.findViewById(R.id.cycle_image_admin);
            CycleName = itemView.findViewById(R.id.cycle_name_admin);
            CycleType = itemView.findViewById(R.id.cycle_type_admin);
            RentalStation = itemView.findViewById(R.id.rental_station_admin);
            CyclePrice = itemView.findViewById(R.id.cycle_price_admin);
            CycleDescription = itemView.findViewById(R.id.cycle_description_admin);
            edit = itemView.findViewById(R.id.edit_cycle);
        }
    }
}
package com.example.citycyclerentals.AdminInterfaces;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.citycyclerentals.Classes.RentalStationClass;
import com.example.citycyclerentals.DatabasePackage.DatabaseHelper;
import com.example.citycyclerentals.R;

import java.util.List;

public class ManageRentalStationsAdapter extends RecyclerView.Adapter<ManageRentalStationsAdapter.ViewHolder> {
    private List<RentalStationClass> rentalStationClassList;
    private final Context context;

    public ManageRentalStationsAdapter(List<RentalStationClass> rentalStationClassList, Context context, DatabaseHelper databaseHelper) {
        this.rentalStationClassList = rentalStationClassList;
        this.context = context;
    }

    public void setSearchedRentalStationListAdmin(List<RentalStationClass> rentalStationClassList) {
        this.rentalStationClassList = rentalStationClassList;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.admin_rental_station_item,parent,false);
        ViewHolder viewHolder = new ViewHolder(view);
        return viewHolder;
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        RentalStationClass rentalStationClass = rentalStationClassList.get(position);
        holder.name.setText(rentalStationClass.getRentalStation());

        holder.edit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(context, EditRentalStationActivity.class);
                intent.putExtra("RentalStationID",rentalStationClass.getRentalStationID());
                context.startActivity(intent);
            }
        });
    }

    @Override
    public int getItemCount() {
        return rentalStationClassList.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder{
        TextView name;
        Button edit;
        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            name = itemView.findViewById(R.id.rental_station_item);
            edit = itemView.findViewById(R.id.edit_rental_station_button);
        }
    }
}

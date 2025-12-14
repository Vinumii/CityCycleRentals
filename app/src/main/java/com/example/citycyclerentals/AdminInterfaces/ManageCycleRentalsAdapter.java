package com.example.citycyclerentals.AdminInterfaces;

import android.content.Context;
import android.icu.text.SimpleDateFormat;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.citycyclerentals.Classes.CycleRentalClass;
import com.example.citycyclerentals.DatabasePackage.DatabaseHelper;
import com.example.citycyclerentals.R;

import java.util.List;
import java.util.Locale;

public class ManageCycleRentalsAdapter extends RecyclerView.Adapter<ManageCycleRentalsAdapter.ViewHolder> {
    List<CycleRentalClass> cycleRentalClassList;
    DatabaseHelper databaseHelper;
    Context context;

    public ManageCycleRentalsAdapter(List<CycleRentalClass> cycleRentalClassList, DatabaseHelper databaseHelper, Context context) {
        this.cycleRentalClassList = cycleRentalClassList;
        this.databaseHelper = databaseHelper;
        this.context = context;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.admin_cycle_booking_item, parent, false);
        ViewHolder viewHolder = new ViewHolder(view);
        return viewHolder;
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        CycleRentalClass cycleRentalClass = cycleRentalClassList.get(position);
        holder.CycleRentalID.setText("Cycle Rental ID: "+cycleRentalClass.getCycleRentalID());
        holder.CycleName.setText(databaseHelper.getCycleNameForRentals(cycleRentalClass.getCycleID()));
        holder.CyclePrice.setText("Total Price: "+databaseHelper.getCyclePriceForRentals(cycleRentalClass.getCycleID()));
        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault());
        String bookingPlacedDate1 = dateFormat.format(cycleRentalClass.getCycleRentalPlacedDate());
        String bookingPlacedDate2 = dateFormat.format(cycleRentalClass.getCycleReservedDate());
        holder.RentalPlacedDate.setText(bookingPlacedDate1);
        holder.BookedDate.setText(bookingPlacedDate2);
        holder.UserName.setText("User Name: "+databaseHelper.getUserNameForRentals(cycleRentalClass.getUserID()));
    }

    @Override
    public int getItemCount() {
        return cycleRentalClassList.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder{
        private TextView CycleRentalID, CycleName, CyclePrice, BookedDate, RentalPlacedDate, UserName;
        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            CycleRentalID = itemView.findViewById(R.id.cycle_booking_id);
            CycleName = itemView.findViewById(R.id.cycle_name_cycle_booking);
            CyclePrice = itemView.findViewById(R.id.cycle_booking_price_cycle_booking);
            BookedDate = itemView.findViewById(R.id.booked_date_cycle_booking);
            RentalPlacedDate = itemView.findViewById(R.id.date_cycle_booking);
            UserName = itemView.findViewById(R.id.user_id_cycle_booking);
        }
    }
}
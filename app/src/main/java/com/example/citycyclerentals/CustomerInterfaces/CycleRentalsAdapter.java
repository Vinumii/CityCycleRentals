package com.example.citycyclerentals.CustomerInterfaces;

import android.content.Context;
import android.icu.text.SimpleDateFormat;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.citycyclerentals.Classes.CycleRentalClass;
import com.example.citycyclerentals.DatabasePackage.DatabaseHelper;
import com.example.citycyclerentals.R;
import com.google.android.material.imageview.ShapeableImageView;

import java.util.List;
import java.util.Locale;

public class CycleRentalsAdapter extends RecyclerView.Adapter<CycleRentalsAdapter.ViewHolder> {
    List<CycleRentalClass> cycleRentalClassList;
    DatabaseHelper databaseHelper;
    Context context;

    public CycleRentalsAdapter(List<CycleRentalClass> cycleRentalClassList, DatabaseHelper databaseHelper, Context context) {
        this.cycleRentalClassList = cycleRentalClassList;
        this.databaseHelper = databaseHelper;
        this.context = context;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.cycle_booking_item, parent, false);
        ViewHolder viewHolder = new ViewHolder(view);
        return viewHolder;
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        CycleRentalClass cycleRentalClass = cycleRentalClassList.get(position);
        holder.CycleName.setText(databaseHelper.getCycleNameForRentals(cycleRentalClass.getCycleID()));
        holder.CyclePrice.setText("Total Price: "+databaseHelper.getCyclePriceForRentals(cycleRentalClass.getCycleID()));
        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault());
        String bookingPlacedDate1 = dateFormat.format(cycleRentalClass.getCycleRentalPlacedDate());
        String bookingPlacedDate2 = dateFormat.format(cycleRentalClass.getCycleReservedDate());
        holder.RentalPlacedDate.setText(bookingPlacedDate1);
        holder.BookedDate.setText(bookingPlacedDate2);
        holder.CycleImage.setImageBitmap(databaseHelper.getCycleDetails(cycleRentalClass.getCycleID()).getCycleImage());
        Animation animation = AnimationUtils.loadAnimation(holder.itemView.getContext(), android.R.anim.slide_in_left);
        holder.itemView.startAnimation(animation);
    }

    @Override
    public int getItemCount() {
        return cycleRentalClassList.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder{
        private TextView CycleName, CyclePrice, BookedDate, RentalPlacedDate, TimeBooked;
        private ShapeableImageView CycleImage;
        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            CycleName = itemView.findViewById(R.id.cycle_name);
            CyclePrice = itemView.findViewById(R.id.total_price);
            BookedDate = itemView.findViewById(R.id.cycle_booked_date);
            RentalPlacedDate = itemView.findViewById(R.id.cycle_date);
            CycleImage = itemView.findViewById(R.id.cycle_image);
            TimeBooked = itemView.findViewById(R.id.cycle_booked_time);
            TimeBooked.setVisibility(View.GONE);
        }
    }
}
package com.example.citycyclerentals.AdminInterfaces;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.citycyclerentals.Classes.CycleDetailsClass;
import com.example.citycyclerentals.R;

import java.util.List;

public class CycleDetailsViewAdapter extends RecyclerView.Adapter<CycleDetailsViewAdapter.ViewHolder> {
    private List<CycleDetailsClass> cycleDetailsClassList;

    public CycleDetailsViewAdapter(List<CycleDetailsClass> cycleDetailsClassList) {
        this.cycleDetailsClassList = cycleDetailsClassList;
    }


    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.admin_cycle_detail_item, parent, false);
        ViewHolder viewHolder = new ViewHolder(view);
        return viewHolder;
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        CycleDetailsClass cycleDetailsClass = cycleDetailsClassList.get(position);
        holder.CycleDetail.setText(cycleDetailsClass.getCycleDetail());
    }

    @Override
    public int getItemCount() {
        return cycleDetailsClassList.size();
    }

    public class ViewHolder extends RecyclerView.ViewHolder {
        private TextView CycleDetail;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            CycleDetail=itemView.findViewById(R.id.cycle_detail_name);
        }
    }
}
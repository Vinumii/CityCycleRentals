package com.example.citycyclerentals.AdminInterfaces;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.recyclerview.widget.RecyclerView;

import com.example.citycyclerentals.Classes.PromotionClass;
import com.example.citycyclerentals.DatabasePackage.DatabaseHelper;
import com.example.citycyclerentals.R;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.imageview.ShapeableImageView;
import com.google.android.material.textview.MaterialTextView;

import java.util.List;

public class ManagePromotionsAdapter extends RecyclerView.Adapter<ManagePromotionsAdapter.ViewHolder> {
    private List<PromotionClass> promotionClassList;
    private final Context context;
    private final DatabaseHelper databaseHelper;

    public ManagePromotionsAdapter(List<PromotionClass> promotionClassList, Context context, DatabaseHelper databaseHelper) {
        this.promotionClassList = promotionClassList;
        this.context = context;
        this.databaseHelper = databaseHelper;
    }

    public void setSearchedPromotionListAdmin(List<PromotionClass> promotionClassList) {
        this.promotionClassList = promotionClassList;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.admin_promotion_item,parent,false);
        ViewHolder viewHolder = new ViewHolder(view);
        return viewHolder;
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        PromotionClass promotionClass = promotionClassList.get(position);
        holder.PromotionImage.setImageBitmap(promotionClass.getPromotionImage());
        holder.PromotionName.setText(promotionClass.getPromotionTitle());
        holder.PromotionDescription.setText(promotionClass.getPromotionDescription());
        holder.PromotionType.setText(promotionClass.getPromotionType());

        holder.delete.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                AlertDialog.Builder alertDialog = new AlertDialog.Builder(context);
                alertDialog.setTitle("Delete Promotion Item");
                alertDialog.setMessage("Are you sure you want to delete this Promotion?");
                alertDialog.setPositiveButton("Yes", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        int promotionID = promotionClass.getPromotionID();
                        if(databaseHelper.deletePromotionItem(promotionClass.getPromotionID())){
                            setPromotionItemsList();
                            Toast.makeText(context, "Promotion with ID " + promotionID + "is Deleted Successfully!", Toast.LENGTH_LONG).show();
                        }else {
                            Toast.makeText(context, "Failed to delete Promotion", Toast.LENGTH_LONG).show();
                        }
                    }
                });
                alertDialog.setNegativeButton("No", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        Toast.makeText(context, "Cancelled", Toast.LENGTH_LONG).show();
                    }
                });
                alertDialog.show();
            }
        });

        holder.edit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(context, EditPromotionActivity.class);
                intent.putExtra("PromotionID",promotionClass.getPromotionID());
                context.startActivity(intent);
            }
        });
    }

    @Override
    public int getItemCount() {
        return promotionClassList.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder{
        ShapeableImageView PromotionImage;
        MaterialTextView PromotionName, PromotionDescription, PromotionType;
        MaterialButton edit, delete;
        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            PromotionImage = itemView.findViewById(R.id.promotion_image_admin);
            PromotionName = itemView.findViewById(R.id.promotion_title_admin);
            PromotionDescription = itemView.findViewById(R.id.promotion_description_admin);
            PromotionType = itemView.findViewById(R.id.promotion_type_admin);
            edit = itemView.findViewById(R.id.edit_promotion_button);
            delete = itemView.findViewById(R.id.delete_promotion_button);
        }
    }

    public void setPromotionItemsList(){
        this.promotionClassList = databaseHelper.get_promotion_items_for_admin();
        notifyDataSetChanged();
    }
}
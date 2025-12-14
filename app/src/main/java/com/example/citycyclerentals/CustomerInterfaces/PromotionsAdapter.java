package com.example.citycyclerentals.CustomerInterfaces;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.citycyclerentals.Classes.PromotionClass;
import com.example.citycyclerentals.DatabasePackage.DatabaseHelper;
import com.example.citycyclerentals.R;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.imageview.ShapeableImageView;
import com.google.android.material.textview.MaterialTextView;

import java.util.List;

public class PromotionsAdapter extends RecyclerView.Adapter<PromotionsAdapter.ViewHolder> {
    private List<PromotionClass> promotionClassList;
    private  int UserID;

    public PromotionsAdapter(List<PromotionClass> promotionClassList, Context context, DatabaseHelper databaseHelper, int userID) {
        this.promotionClassList = promotionClassList;
        this.UserID = userID;
    }

    public void setSearchedPromotionList(List<PromotionClass> promotionClassList) {
        this.promotionClassList = promotionClassList;
        notifyDataSetChanged();
    }

    public void setPromotionList(List<PromotionClass> promotionClassList) {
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
        Animation animation = AnimationUtils.loadAnimation(holder.itemView.getContext(), android.R.anim.slide_in_left);
        holder.itemView.startAnimation(animation);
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
            edit.setVisibility(View.GONE);
            delete.setVisibility(View.GONE);
        }
    }
}
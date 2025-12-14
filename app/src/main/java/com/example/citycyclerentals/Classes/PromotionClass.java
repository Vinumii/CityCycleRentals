package com.example.citycyclerentals.Classes;

import android.graphics.Bitmap;

public class PromotionClass {
    private int PromotionID;
    private String PromotionType;
    private String PromotionTitle;
    private String PromotionDescription;
    private Bitmap PromotionImage;

    public PromotionClass() {}

    public PromotionClass(int promotionID, String promotionType, String promotionTitle, String promotionDescription, Bitmap promotionImage) {
        PromotionID = promotionID;
        PromotionType = promotionType;
        PromotionTitle = promotionTitle;
        PromotionDescription = promotionDescription;
        PromotionImage = promotionImage;
    }

    public PromotionClass(String promotionType, String promotionTitle, String promotionDescription, Bitmap promotionImage) {
        PromotionType = promotionType;
        PromotionTitle = promotionTitle;
        PromotionDescription = promotionDescription;
        PromotionImage = promotionImage;
    }

    public PromotionClass(String promotionTitle, String promotionDescription, Bitmap promotionImage) {
        PromotionTitle = promotionTitle;
        PromotionDescription = promotionDescription;
        PromotionImage = promotionImage;
    }

    public int getPromotionID() {
        return PromotionID;
    }

    public void setPromotionID(int promotionID) {
        PromotionID = promotionID;
    }

    public String getPromotionType() {
        return PromotionType;
    }

    public void setPromotionType(String promotionType) {
        PromotionType = promotionType;
    }

    public String getPromotionTitle() {
        return PromotionTitle;
    }

    public void setPromotionTitle(String promotionTitle) {
        PromotionTitle = promotionTitle;
    }

    public String getPromotionDescription() {
        return PromotionDescription;
    }

    public void setPromotionDescription(String promotionDescription) {
        PromotionDescription = promotionDescription;
    }

    public Bitmap getPromotionImage() {
        return PromotionImage;
    }

    public void setPromotionImage(Bitmap promotionImage) {
        PromotionImage = promotionImage;
    }
}
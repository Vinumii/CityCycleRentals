package com.example.citycyclerentals.AdminInterfaces;

import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.provider.MediaStore;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.citycyclerentals.Classes.PromotionClass;
import com.example.citycyclerentals.DatabasePackage.DatabaseHelper;
import com.example.citycyclerentals.R;
import com.google.android.material.imageview.ShapeableImageView;
import com.google.android.material.textfield.TextInputEditText;

public class EditPromotionActivity extends AppCompatActivity {
    private static final int PICK_IMAGE_REQUEST = 98;
    private Bitmap image_to_store;
    PromotionClass promotionClass;
    private DatabaseHelper databaseHelper;
    int PromotionID;
    Spinner PromotionTypeEditSpinner;
    TextInputEditText UpdatingPromotionTitle, UpdatingPromotionDescription;
    ShapeableImageView UpdatingPromotionImage;
    Button UpdatePromotionButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_edit_promotion);

        databaseHelper = new DatabaseHelper(this);
        databaseHelper.OpenDB();
        Intent intent = getIntent();
        PromotionID = intent.getIntExtra("PromotionID",0);
        PromotionTypeEditSpinner=(Spinner) findViewById(R.id.Promotion_type_Spinner_edit);
        UpdatingPromotionTitle = findViewById(R.id.edit_Promotion_title_text_field);
        UpdatingPromotionDescription=findViewById(R.id.edit_Promotion_description_text_field);
        UpdatingPromotionImage=(ShapeableImageView) findViewById(R.id.Promotion_image_edit);
        UpdatePromotionButton=findViewById(R.id.edit_Promotion_material_button);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        String[] typeOptions = {"Offer", "Discount"};
        ArrayAdapter<String> adapter = new ArrayAdapter(this, android.R.layout.simple_spinner_item, typeOptions);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        PromotionTypeEditSpinner.setAdapter(adapter);

        UpdatingPromotionImage.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                selectImage();
            }
        });

        UpdatePromotionButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                updatePromotion();
            }
        });

        setPromotionDetails();
    }

    private void selectImage() {
        try{
            Intent intent = new Intent();
            intent.setType("image/*");
            intent.setAction(Intent.ACTION_GET_CONTENT);
            startActivityForResult(intent, PICK_IMAGE_REQUEST);
        }catch(Exception e){
            Toast.makeText(getApplicationContext(), e.getMessage(), Toast.LENGTH_LONG).show();
        }
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        try{
            super.onActivityResult(requestCode, resultCode, data);
            if(requestCode == PICK_IMAGE_REQUEST && resultCode == RESULT_OK && data != null && data.getData() != null){
                Uri image_path = data.getData();
                image_to_store= MediaStore.Images.Media.getBitmap(getContentResolver(), image_path);
                UpdatingPromotionImage.setImageBitmap(image_to_store);
            }
        }catch(Exception e){
            Toast.makeText(getApplicationContext(), e.getMessage(), Toast.LENGTH_LONG).show();
        }
    }

    private void setPromotionDetails(){
        promotionClass = databaseHelper.getPromotionDetails(PromotionID);
        image_to_store = promotionClass.getPromotionImage();
        UpdatingPromotionImage.setImageBitmap(image_to_store);
        UpdatingPromotionTitle.setText(promotionClass.getPromotionTitle());
        UpdatingPromotionDescription.setText(promotionClass.getPromotionDescription());

        if(promotionClass.getPromotionType().equals("Offer")){
            PromotionTypeEditSpinner.setSelection(0);
        }else{
            PromotionTypeEditSpinner.setSelection(1);
        }
    }

    private boolean areBitmapsEqual(Bitmap bitmap1, Bitmap bitmap2) {
        if (bitmap1 == null && bitmap2 == null) {
            return true; // Both are null, considered equal
        }
        if (bitmap1 == null || bitmap2 == null) {
            return false; // One is null and the promotion is not
        }
        if (bitmap1.getWidth() != bitmap2.getWidth() || bitmap1.getHeight() != bitmap2.getHeight()) {
            return false; // Dimensions are not equal
        }

        // Compare pixel data
        for (int x = 0; x < bitmap1.getWidth(); x++) {
            for (int y = 0; y < bitmap1.getHeight(); y++) {
                if (bitmap1.getPixel(x, y) != bitmap2.getPixel(x, y)) {
                    return false; // Pixels differ
                }
            }
        }
        return true; // All pixels are equal
    }

    private void updatePromotion() {
        if (UpdatingPromotionTitle.getText().toString().isEmpty() || UpdatingPromotionDescription.getText().toString().isEmpty() || image_to_store == null) {
            Toast.makeText(this, "Please Fill all the Fields!", Toast.LENGTH_LONG).show();
            return;
        }

        if (databaseHelper.isPromotionTitleDuplicate(PromotionID, UpdatingPromotionTitle.getText().toString())) {
            Toast.makeText(this, "You are Duplicating a Promotion Title!", Toast.LENGTH_SHORT).show();
            return;
        }

        if (PromotionTypeEditSpinner.getSelectedItem().toString().equals(promotionClass.getPromotionType()) && UpdatingPromotionTitle.getText().toString().equals(promotionClass.getPromotionTitle()) && UpdatingPromotionDescription.getText().toString().equals(promotionClass.getPromotionDescription()) && areBitmapsEqual(image_to_store, promotionClass.getPromotionImage())) {
            Toast.makeText(EditPromotionActivity.this, "Please Update at least One Field!", Toast.LENGTH_SHORT).show();
            return;
        }

        PromotionClass updatedPromotion = new PromotionClass(PromotionTypeEditSpinner.getSelectedItem().toString(), UpdatingPromotionTitle.getText().toString(), UpdatingPromotionDescription.getText().toString(), image_to_store);

        if (databaseHelper.updatePromotion(updatedPromotion, PromotionID)) {
            Toast.makeText(this, "Promotion Mended Successfully!", Toast.LENGTH_LONG).show();
            UpdatingPromotionTitle.setText("");
            UpdatingPromotionDescription.setText("");
            UpdatingPromotionImage.setImageBitmap(null); // To clear the current image first
            UpdatingPromotionImage.setImageResource(R.drawable.add_photo_alternate_24px);
            UpdatingPromotionImage.setScaleType(ImageView.ScaleType.CENTER);
            Intent intent = new Intent(EditPromotionActivity.this, ManagePromotionsActivity.class);
            finish();
            startActivity(intent);
        } else {
            Toast.makeText(this, "Promotion Mending Failed!", Toast.LENGTH_LONG).show();
        }
    }
}
package com.example.citycyclerentals.AdminInterfaces;

import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.provider.MediaStore;
import android.view.View;
import android.widget.ArrayAdapter;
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
import com.google.android.material.button.MaterialButton;
import com.google.android.material.imageview.ShapeableImageView;
import com.google.android.material.textfield.TextInputEditText;

public class AddPromotionActivity extends AppCompatActivity {
    private static final int PICK_IMAGE_REQUEST = 98;
    private Bitmap image_to_store;
    private TextInputEditText PromotionTitleEditText, PromotionDescriptionEditText;
    ShapeableImageView PromotionImage;
    Spinner TypeSpinner;
    private DatabaseHelper databaseHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_add_promotion);

        databaseHelper = new DatabaseHelper(this);
        databaseHelper.OpenDB();
        TypeSpinner = (Spinner) findViewById(R.id.Promotion_type_Spinner_add);
        PromotionTitleEditText = (TextInputEditText) findViewById(R.id.add_Promotion_title_text_field);
        PromotionDescriptionEditText = (TextInputEditText) findViewById(R.id.add_Promotion_description_text_field);
        PromotionImage = (ShapeableImageView) findViewById(R.id.Promotion_image_add);
        MaterialButton addPromotionButton = (MaterialButton) findViewById(R.id.add_Promotion_material_button);
        addPromotionButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                AddPromotion();
            }
        });

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        PromotionImage.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                ChooseImage();
            }
        });

        String[] typeOptions = {"Offer", "Discount"};
        ArrayAdapter<String> adapter = new ArrayAdapter(this, android.R.layout.simple_spinner_item, typeOptions);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        TypeSpinner.setAdapter(adapter);
    }

    private void ChooseImage(){
        try{
            Intent intent = new Intent();
            intent.setType("image/*");
            intent.setAction(Intent.ACTION_GET_CONTENT);
            startActivityForResult(intent, PICK_IMAGE_REQUEST);

        }catch(Exception e){
            Toast.makeText(getApplicationContext(), e.getMessage(), Toast.LENGTH_SHORT).show();
        }
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        try{
            super.onActivityResult(requestCode, resultCode, data);
            if(requestCode == PICK_IMAGE_REQUEST && resultCode == RESULT_OK && data != null && data.getData() != null){
                Uri image_path = data.getData();
                image_to_store= MediaStore.Images.Media.getBitmap(getContentResolver(), image_path);
                PromotionImage.setImageBitmap(image_to_store);
            }
        }catch(Exception e){
            Toast.makeText(getApplicationContext(), e.getMessage(), Toast.LENGTH_SHORT).show();
        }
    }

    private void AddPromotion() {
        if(PromotionTitleEditText.getText().toString().isEmpty() || PromotionDescriptionEditText.getText().toString().isEmpty() || image_to_store==null){
            Toast.makeText(this, "Please Fill all the Fields!", Toast.LENGTH_LONG).show();
        } else if (databaseHelper.CheckPromotionExists(PromotionTitleEditText.getText().toString())) {
            Toast.makeText(this, "This Promotion Title Already Exists!", Toast.LENGTH_LONG).show();
        } else{
            PromotionClass PromotionClass = new PromotionClass(TypeSpinner.getSelectedItem().toString(), PromotionTitleEditText.getText().toString(), PromotionDescriptionEditText.getText().toString(), image_to_store);
            if(databaseHelper.addPromotion(PromotionClass)){
                Toast.makeText(this, "Promotion Added Successfully!", Toast.LENGTH_LONG).show();
                PromotionTitleEditText.setText("");
                PromotionDescriptionEditText.setText("");
                PromotionImage.setImageResource(R.drawable.add_photo_alternate_24px);
                PromotionImage.setScaleType(ImageView.ScaleType.CENTER);
                Intent intent = new Intent(AddPromotionActivity.this, ManagePromotionsActivity.class);
                finish();
                startActivity(intent);
            }else{
                Toast.makeText(this, "Promotion Addition Failed!", Toast.LENGTH_LONG).show();
            }
        }
    }
}
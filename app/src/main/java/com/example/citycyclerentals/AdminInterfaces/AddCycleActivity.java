package com.example.citycyclerentals.AdminInterfaces;

import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.provider.MediaStore;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatSpinner;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.citycyclerentals.Classes.CycleClass;
import com.example.citycyclerentals.Classes.CycleDetailsClass;
import com.example.citycyclerentals.Classes.CycleDetailsFieldsClass;
import com.example.citycyclerentals.Classes.RentalStationClass;
import com.example.citycyclerentals.DatabasePackage.DatabaseHelper;
import com.example.citycyclerentals.R;
import com.google.android.material.imageview.ShapeableImageView;
import com.google.android.material.textfield.TextInputEditText;

import java.util.ArrayList;
import java.util.List;

public class AddCycleActivity extends AppCompatActivity {
    private static final int PICK_IMAGE_REQUEST = 98;
    private DatabaseHelper databaseHelper;
    private Uri image_path;
    private Bitmap image_to_store;
    TextInputEditText CycleName,CycleDescription, CyclePrice;
    AppCompatSpinner CycleTypeSpinner, RentalStationSpinner;
    ShapeableImageView CycleImage;
    Button AddCycle, AddCycleDetails;
    LinearLayout CycleDetailContainer;
    List<CycleDetailsFieldsClass> cycleDetailsFieldsClassList;
    List<RentalStationClass> rentalStationClassList;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_add_cycle);

        databaseHelper = new DatabaseHelper(this);
        databaseHelper.OpenDB();
        Intent intent = getIntent();
        CycleName=(TextInputEditText)findViewById(R.id.cycle_name_add);
        CycleDescription=(TextInputEditText)findViewById(R.id.cycle_description_add);
        CyclePrice=(TextInputEditText)findViewById(R.id.cycle_price_add);
        CycleTypeSpinner = (AppCompatSpinner) findViewById(R.id.Cycle_type_Spinner_add);
        RentalStationSpinner = (AppCompatSpinner) findViewById(R.id.Rental_station_Spinner_add);
        CycleImage=(ShapeableImageView) findViewById(R.id.cycle_image_add);
        AddCycle=(Button) findViewById(R.id.add_cycle_button);
        AddCycleDetails=(Button) findViewById(R.id.add_cycle_detail_button);
        CycleDetailContainer= (LinearLayout) findViewById(R.id.cycle_detail_container);
        cycleDetailsFieldsClassList=new ArrayList<>();

        CycleImage.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                ChooseImage();
            }
        });
        AddCycle.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                CycleInsert();
            }
        });
        AddCycleDetails.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                AddDetails();
            }
        });

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        String[] typeOptions = {"Motor", "Foot", "Electric"};
        ArrayAdapter<String> adapter = new ArrayAdapter(this, android.R.layout.simple_spinner_item, typeOptions);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        CycleTypeSpinner.setAdapter(adapter);

        rentalStationClassList = databaseHelper.getRentalStations();
        List<String> rentalStations = new ArrayList<>();
        for (RentalStationClass rentalStationClass : rentalStationClassList) {
            rentalStations.add(rentalStationClass.getRentalStation());
        }

        ArrayAdapter<String> adapter3 = new ArrayAdapter(this, android.R.layout.simple_spinner_item, rentalStations);
        adapter3.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        RentalStationSpinner.setAdapter(adapter3);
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
                image_path=data.getData();
                image_to_store= MediaStore.Images.Media.getBitmap(getContentResolver(),image_path);
                CycleImage.setImageBitmap(image_to_store);
            }
        }catch(Exception e){
            Toast.makeText(getApplicationContext(), e.getMessage(), Toast.LENGTH_SHORT).show();
        }
    }

    private void CycleInsert(){
        if(CycleName.getText().toString().isEmpty() || CycleDescription.getText().toString().isEmpty() || CyclePrice.getText().toString().isEmpty() ||  CycleImage.getDrawable()==null || image_to_store==null){
            Toast.makeText(getApplicationContext(), "Please Fill all the Fields!", Toast.LENGTH_SHORT).show();
        }  else if (databaseHelper.CheckCycleNameExists(CycleName.getText().toString())) {
            Toast.makeText(this, "This Cycle Name Already Exists!", Toast.LENGTH_LONG).show();
        } else {
            double cyclePriceValue;
            try {
                // Correctly read the text from EditText and parse it
                cyclePriceValue = Double.parseDouble(CyclePrice.getText().toString());
            } catch (NumberFormatException e) {
                Toast.makeText(AddCycleActivity.this, "Dear Admin, Price must be a valid number", Toast.LENGTH_SHORT).show();
                return;
            }

            int RentalStationID = -1;
            for (RentalStationClass roomTypeClass : rentalStationClassList) {
                if (roomTypeClass.getRentalStation().equals(RentalStationSpinner.getSelectedItem().toString())) {
                    RentalStationID = roomTypeClass.getRentalStationID();
                    break;
                }
            }

            List<CycleDetailsClass> cycleDetails = new ArrayList<>();
            for(int i=0;i<cycleDetailsFieldsClassList.size();i++){
                CycleDetailsFieldsClass cycleDetailsFieldsClass = cycleDetailsFieldsClassList.get(i);
                String cycleDetail = cycleDetailsFieldsClass.getCycleDetail().getText().toString().trim();
                if(!cycleDetail.isEmpty()){
                    CycleDetailsClass cycleDetailsClass1 = new CycleDetailsClass(cycleDetail);
                    cycleDetails.add(cycleDetailsClass1);
                }
            }

            if (cycleDetails.isEmpty()){
                Toast.makeText(this, "Please enter at least one Cycle Detail!", Toast.LENGTH_SHORT).show();
            } else {
                CycleClass cycleClass = new CycleClass(CycleName.getText().toString(),CycleDescription.getText().toString(), cyclePriceValue, image_to_store, CycleTypeSpinner.getSelectedItem().toString(), RentalStationID);
                int CycleID = databaseHelper.add_new_cycle(cycleClass);
                if(CycleID!=-1){
                    if (databaseHelper.addCycleDetails(cycleDetails,CycleID)) {
                        Toast.makeText(getApplicationContext(), "Cycle Added Successfully!", Toast.LENGTH_SHORT).show();
                        CycleName.setText("");
                        CycleDescription.setText("");
                        CyclePrice.setText("");
                        CycleImage.setImageResource(R.drawable.add_photo_alternate_24px);
                        CycleImage.setScaleType(ImageView.ScaleType.CENTER);
                        CycleDetailContainer.removeAllViews();
                        cycleDetailsFieldsClassList.clear();
                        Intent intent = new Intent(AddCycleActivity.this, ManageCyclesActivity.class);
                        finish();
                        startActivity(intent);
                    }else{
                        Toast.makeText(getApplicationContext(), "Cycle adding with details failed!", Toast.LENGTH_SHORT).show();
                    }
                }else{
                    Toast.makeText(getApplicationContext(), "Cycle adding failed!", Toast.LENGTH_SHORT).show();
                }
            }
        }
    }

    private void AddDetails(){

        LayoutInflater inflater = LayoutInflater.from(this);
        View DetailLayout = inflater.inflate(R.layout.admin_add_cycle_detail_item,CycleDetailContainer,false);

        EditText CycleDetail = DetailLayout.findViewById(R.id.detail_name);
        ImageView removeDetail = DetailLayout.findViewById(R.id.RemoveDetail);

        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, // Width
                ViewGroup.LayoutParams.WRAP_CONTENT  // Height
        );
        layoutParams.setMargins(0, dpToPx(10), 0, 0); // Left, Top, Right, Bottom margins
        DetailLayout.setLayoutParams(layoutParams);

        CycleDetailContainer.addView(DetailLayout);
        CycleDetailsFieldsClass cycleDetailsFieldsClass = new CycleDetailsFieldsClass(CycleDetail);
        cycleDetailsFieldsClassList.add(cycleDetailsFieldsClass);

        removeDetail.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                CycleDetailContainer.removeView(DetailLayout);
                cycleDetailsFieldsClassList.remove(cycleDetailsFieldsClass);
            }
        });
    }

    private int dpToPx(int dp) {
        return (int) (dp * getResources().getDisplayMetrics().density);
    }
}
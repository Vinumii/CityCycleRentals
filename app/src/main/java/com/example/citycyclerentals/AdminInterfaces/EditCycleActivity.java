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
import android.widget.Spinner;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import com.example.citycyclerentals.Classes.*;
import com.example.citycyclerentals.DatabasePackage.DatabaseHelper;
import com.example.citycyclerentals.R;
import com.google.android.material.imageview.ShapeableImageView;

import java.util.ArrayList;
import java.util.List;

public class EditCycleActivity extends AppCompatActivity {

    private static final int PICK_IMAGE_REQUEST = 98;
    CycleClass cycleClass;
    private DatabaseHelper databaseHelper;
    private Uri image_path;
    private Bitmap image_to_store;
    int CycleID;
    EditText CycleName, CycleDescription, CyclePrice;
    ShapeableImageView CycleImage;
    Button UpdateCycle, AddCycleDetailEdit;
    Spinner CycleTypeEditSpinner, RentalStationEditSpinner;
    LinearLayout CycleDetailsContainer;
    List<CycleDetailsFieldsClass> cycleDetailsFieldsClassList;
    List<RentalStationClass> rentalStationClassList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_edit_cycle);
        databaseHelper = new DatabaseHelper(this);
        databaseHelper.OpenDB();
        Intent intent = getIntent();
        CycleID = intent.getIntExtra("CycleID",0);

        CycleName=(EditText)findViewById(R.id.cycle_name_edit);
        CycleDescription=(EditText)findViewById(R.id.cycle_description_edit);
        CyclePrice=(EditText)findViewById(R.id.cycle_price_edit);
        CycleImage=(ShapeableImageView) findViewById(R.id.cycle_image_edit);
        UpdateCycle=(Button) findViewById(R.id.edit_cycle_button);
        AddCycleDetailEdit=(Button) findViewById(R.id.edit_cycle_detail_button);
        CycleDetailsContainer= (LinearLayout) findViewById(R.id.edit_cycle_detail_container);
        CycleTypeEditSpinner = (Spinner) findViewById(R.id.Cycle_type_Spinner_edit);
        RentalStationEditSpinner = (Spinner) findViewById(R.id.Rental_station_Spinner_edit);
        cycleDetailsFieldsClassList=new ArrayList<>();

        String[] typeOptions = {"Motor", "Foot", "Electric"};
        ArrayAdapter<String> adapter = new ArrayAdapter(this, android.R.layout.simple_spinner_item, typeOptions);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        CycleTypeEditSpinner.setAdapter(adapter);

        rentalStationClassList = databaseHelper.getRentalStations();
        List<String> rentalStations = new ArrayList<>();
        for (RentalStationClass rentalStationClass : rentalStationClassList) {
            rentalStations.add(rentalStationClass.getRentalStation());
        }

        ArrayAdapter<String> adapter3 = new ArrayAdapter(this, android.R.layout.simple_spinner_item, rentalStations);
        adapter3.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        RentalStationEditSpinner.setAdapter(adapter3);

        setCycleDetails();
        CycleImage.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                ChooseImage();
            }
        });
        AddCycleDetailEdit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                AddNewCycleDetail();
            }
        });
        UpdateCycle.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                UpdateCycleDetails();
            }
        });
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

    private void setCycleDetails(){
        cycleClass = databaseHelper.getCycleDetails(CycleID);
        CycleName.setText(cycleClass.getCycleName());
        CycleDescription.setText(cycleClass.getCycleDescription());
        CyclePrice.setText(String.valueOf(cycleClass.getCyclePrice()));

        if(cycleClass.getCycleType().equals("Motor")){
            CycleTypeEditSpinner.setSelection(0);
        } else if (cycleClass.getCycleType().equals("Foot")) {
            CycleTypeEditSpinner.setSelection(1);
        }else {
            CycleTypeEditSpinner.setSelection(2);
        }

        int position = -1;
        for (int i = 0; i < rentalStationClassList.size(); i++) {
            if (rentalStationClassList.get(i).getRentalStationID() == cycleClass.getRentalStationID()) {
                position = i;
                break;
            }
        }
        if (position != -1) {
            RentalStationEditSpinner.setSelection(position);
        }

        image_to_store=cycleClass.getCycleImage();
        CycleImage.setImageBitmap(image_to_store);

        List<CycleDetailsClass> existingCycleDetails = databaseHelper.getCycleDetailsDetails(CycleID);
        for (CycleDetailsClass cycleDetailsClass : existingCycleDetails) {
            addExistingCycleDetails(cycleDetailsClass.getCycleDetail());
        }
    }

    private void addExistingCycleDetails(String cycleDetail) {
        LayoutInflater inflater = LayoutInflater.from(this);
        View cycleDetailLayout = inflater.inflate(R.layout.admin_add_cycle_detail_item, CycleDetailsContainer, false);

        EditText CycleDetail = cycleDetailLayout.findViewById(R.id.detail_name);
        ImageView removeCycleDetail = cycleDetailLayout.findViewById(R.id.RemoveDetail);

        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, // Width
                ViewGroup.LayoutParams.WRAP_CONTENT  // Height
        );
        layoutParams.setMargins(0, dpToPx(10), 0, 0); // Left, Top, Right, Bottom margins
        cycleDetailLayout.setLayoutParams(layoutParams);

        CycleDetail.setText(cycleDetail);

        CycleDetailsContainer.addView(cycleDetailLayout);
        CycleDetailsFieldsClass cycleDetailsFieldsClass = new CycleDetailsFieldsClass(CycleDetail);
        cycleDetailsFieldsClassList.add(cycleDetailsFieldsClass);

        removeCycleDetail.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                CycleDetailsContainer.removeView(cycleDetailLayout);
                cycleDetailsFieldsClassList.remove(cycleDetailsFieldsClass);
            }
        });
    }

    private void AddNewCycleDetail() {
        LayoutInflater inflater = LayoutInflater.from(this);
        View cycleDetailLayout = inflater.inflate(R.layout.admin_add_cycle_detail_item, CycleDetailsContainer, false);

        EditText CycleDetail = cycleDetailLayout.findViewById(R.id.detail_name);
        ImageView removeCycleDetail = cycleDetailLayout.findViewById(R.id.RemoveDetail);

        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, // Width
                ViewGroup.LayoutParams.WRAP_CONTENT  // Height
        );
        layoutParams.setMargins(0, dpToPx(10), 0, 0); // Left, Top, Right, Bottom margins
        cycleDetailLayout.setLayoutParams(layoutParams);

        CycleDetailsContainer.addView(cycleDetailLayout);
        CycleDetailsFieldsClass cycleDetailsFieldsClass = new CycleDetailsFieldsClass(CycleDetail);
        cycleDetailsFieldsClassList.add(cycleDetailsFieldsClass);

        removeCycleDetail.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                CycleDetailsContainer.removeView(cycleDetailLayout);
                cycleDetailsFieldsClassList.remove(cycleDetailsFieldsClass);
            }
        });
    }

    private int dpToPx(int dp) {
        return (int) (dp * getResources().getDisplayMetrics().density);
    }

    private void UpdateCycleDetails(){
        if(CycleName.getText().toString().isEmpty() || CycleDescription.getText().toString().isEmpty() || CyclePrice.getText().toString().isEmpty() || CycleImage.getDrawable()==null || image_to_store==null){
            Toast.makeText(getApplicationContext(), "Please Fill all the Fields!", Toast.LENGTH_SHORT).show();
        } else if (databaseHelper.isCycleNameDuplicate(CycleID, CycleName.getText().toString())) {
            Toast.makeText(getApplicationContext(), "You are Duplicating a Cycle Name!", Toast.LENGTH_SHORT).show();
        }else {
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
                int selectedRentalStationID = rentalStationClassList.get(RentalStationEditSpinner.getSelectedItemPosition()).getRentalStationID();
                CycleClass cycleClass = new CycleClass(CycleID, CycleName.getText().toString(), CycleDescription.getText().toString(), Double.parseDouble(CyclePrice.getText().toString()), image_to_store, CycleTypeEditSpinner.getSelectedItem().toString(), selectedRentalStationID);
                if (databaseHelper.updateCycle(cycleClass,CycleID)&&databaseHelper.updateCycleDetails(cycleDetails,CycleID)){
                    Toast.makeText(getApplicationContext(), "Cycle Mended Successfully!", Toast.LENGTH_SHORT).show();
                    Intent intent = new Intent(EditCycleActivity.this, ManageCyclesActivity.class);
                    finish();
                    startActivity(intent);
                }else{
                    Toast.makeText(getApplicationContext(), "Cycle Mending Failed!", Toast.LENGTH_SHORT).show();
                }
            }
        }
    }
}
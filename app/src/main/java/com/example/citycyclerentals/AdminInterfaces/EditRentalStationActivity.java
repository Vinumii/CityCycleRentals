package com.example.citycyclerentals.AdminInterfaces;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.citycyclerentals.Classes.RentalStationClass;
import com.example.citycyclerentals.DatabasePackage.DatabaseHelper;
import com.example.citycyclerentals.R;
import com.google.android.material.imageview.ShapeableImageView;
import com.google.android.material.textfield.TextInputEditText;

public class EditRentalStationActivity extends AppCompatActivity {

    RentalStationClass rentalStationClass;
    private DatabaseHelper databaseHelper;
    int RentalStationID;
    TextInputEditText UpdatingRentalStation;
    Button UpdateRentalStation;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_edit_rental_station);

        databaseHelper = new DatabaseHelper(this);
        databaseHelper.OpenDB();
        Intent intent = getIntent();
        RentalStationID = intent.getIntExtra("RentalStationID",0);
        UpdateRentalStation = findViewById(R.id.updateRentalStationButton);  // Replace 'update_brand_button' with the correct ID from your XML layout
        UpdatingRentalStation = findViewById(R.id.update_rental_station_EditText);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        setBrandDetails();

        UpdateRentalStation.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                UpdateBrandDetails();
            }
        });
    }

    private void setBrandDetails(){
        rentalStationClass = databaseHelper.getRentalStationDetails(RentalStationID);
        UpdatingRentalStation.setText(rentalStationClass.getRentalStation());
    }

    private void UpdateBrandDetails() {
        if (UpdatingRentalStation.getText().toString().isEmpty()) {
            Toast.makeText(getApplicationContext(), "Please fill all the fields!", Toast.LENGTH_LONG).show();
        } else if (databaseHelper.isRentalStationDuplicate(RentalStationID, UpdatingRentalStation.getText().toString())) {
            Toast.makeText(this, "You are Duplicating a Rental Station!", Toast.LENGTH_SHORT).show();
        } else if (UpdatingRentalStation.getText().toString().equals(rentalStationClass.getRentalStation())) {
            Toast.makeText(EditRentalStationActivity.this, "Please Update at least One Detail! ", Toast.LENGTH_SHORT).show();
        }

        else {
            RentalStationClass rentalStationClass1 = new RentalStationClass(UpdatingRentalStation.getText().toString());
            if (databaseHelper.updateRentalStation(rentalStationClass1, RentalStationID)) {
                Toast.makeText(getApplicationContext(), "Rental Station Updated Successfully!", Toast.LENGTH_SHORT).show();
                UpdatingRentalStation.setText("");
                Intent intent = new Intent(EditRentalStationActivity.this, ManageRentalStationsActivity.class);
                finish();
                startActivity(intent);
            }else{
                Toast.makeText(getApplicationContext(), "Rental Station Updating Failed!", Toast.LENGTH_SHORT).show();
            }
        }
    }
}
package com.example.citycyclerentals.AdminInterfaces;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.citycyclerentals.Classes.RentalStationClass;
import com.example.citycyclerentals.DatabasePackage.DatabaseHelper;
import com.example.citycyclerentals.R;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;

public class AddRentalStationActivity extends AppCompatActivity {

    private TextInputEditText RentalStationEditText;
    private DatabaseHelper databaseHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_add_rental_station);

        databaseHelper = new DatabaseHelper(this);
        databaseHelper.OpenDB();
        RentalStationEditText = (TextInputEditText) findViewById(R.id.add_rental_station_edit_text_field);
        MaterialButton addRentalStationButton = (MaterialButton) findViewById(R.id.add_rental_station_material_button);
        addRentalStationButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                AddRentalStation();
            }
        });

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }

    private void AddRentalStation() {
        if(RentalStationEditText.getText().toString().isEmpty()){
            Toast.makeText(this, "Dear Admin, Please fill all the Fields!", Toast.LENGTH_LONG).show();
        } else if (databaseHelper.CheckRentalStationExists(RentalStationEditText.getText().toString())) {
            Toast.makeText(this, "Dear Admin, This Rental Station Already Exists!", Toast.LENGTH_LONG).show();
        } else{
            RentalStationClass roomTypeClass = new RentalStationClass(RentalStationEditText.getText().toString());
            if(databaseHelper.addRentalStation(roomTypeClass)){
                Toast.makeText(this, "Dear Admin, Your Rental Station Addition is Successful!", Toast.LENGTH_LONG).show();
                RentalStationEditText.setText("");
                Intent intent = new Intent(AddRentalStationActivity.this, ManageRentalStationsActivity.class);
                finish();
                startActivity(intent);
            }else{
                Toast.makeText(this, "Rental Station Addition Failed!", Toast.LENGTH_LONG).show();
            }
        }
    }
}
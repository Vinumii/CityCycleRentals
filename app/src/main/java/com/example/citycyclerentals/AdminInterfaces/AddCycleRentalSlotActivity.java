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

import com.example.citycyclerentals.Classes.CycleRentalSlotClass;
import com.example.citycyclerentals.DatabasePackage.DatabaseHelper;
import com.example.citycyclerentals.R;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;

public class AddCycleRentalSlotActivity extends AppCompatActivity {
    private TextInputEditText CycleRentalSlotEditText;
    private DatabaseHelper databaseHelper;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_add_cycle_rental_slot);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        databaseHelper = new DatabaseHelper(this);
        databaseHelper.OpenDB();
        CycleRentalSlotEditText = (TextInputEditText) findViewById(R.id.CycleRentalSlot);
        MaterialButton addCycleRentalSlotButton = (MaterialButton) findViewById(R.id.add_cycle_booking_slot_material_button);
        addCycleRentalSlotButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                AddCycleRentalSlot();
            }
        });
    }

    private void AddCycleRentalSlot() {
        if(CycleRentalSlotEditText.getText().toString().isEmpty()){
            Toast.makeText(this, "Dear Admin, Please fill all the Fields!", Toast.LENGTH_LONG).show();
        } else{
            CycleRentalSlotClass roomTypeClass = new CycleRentalSlotClass(CycleRentalSlotEditText.getText().toString());
            if(databaseHelper.addCycleRentalSlot(roomTypeClass)){
                Toast.makeText(this, "Dear Admin, Your Rental Station Addition is Successful!", Toast.LENGTH_LONG).show();
                CycleRentalSlotEditText.setText("");
                Intent intent = new Intent(AddCycleRentalSlotActivity.this, AdminMainActivity.class);
                startActivity(intent);
            }else{
                Toast.makeText(this, "Rental Station Addition Failed!", Toast.LENGTH_LONG).show();
            }
        }
    }
}
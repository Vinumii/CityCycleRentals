package com.example.citycyclerentals.CustomerInterfaces;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.citycyclerentals.Classes.UserClass;
import com.example.citycyclerentals.DatabasePackage.DatabaseHelper;
import com.example.citycyclerentals.R;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.imageview.ShapeableImageView;

public class CustomerProfileActivity extends AppCompatActivity {
    private TextView nameTextView, emailTextView;
    private MaterialButton editProfileButton;
    ShapeableImageView customerProfile;
    int UserID;
    DatabaseHelper databaseHelper;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_customer_profile);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        Intent intent = getIntent();
        UserID = intent.getIntExtra("UserID", 0);
        databaseHelper = new DatabaseHelper(this);
        databaseHelper.OpenDB();
        nameTextView = findViewById(R.id.nameTextView);
        emailTextView = findViewById(R.id.emailTextView);
        editProfileButton = findViewById(R.id.edit_customer_profile_button);
        customerProfile = findViewById(R.id.customer_profile_edit);

        editProfileButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(CustomerProfileActivity.this,CustomerProfileEditActivity.class);
                intent.putExtra("UserID",UserID);
                startActivity(intent);
            }
        });

        setUpDetails();
    }

    private void setUpDetails() {
        UserClass userClass = databaseHelper.getUserLogged(UserID);
        nameTextView.setText(userClass.getUserFullName());
        emailTextView.setText(userClass.getUserEmail());
        customerProfile.setImageBitmap(userClass.getProfileImage());
    }
}
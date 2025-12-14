package com.example.citycyclerentals.CustomerInterfaces;

import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.provider.MediaStore;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.citycyclerentals.Classes.UserClass;
import com.example.citycyclerentals.DatabasePackage.DatabaseHelper;
import com.example.citycyclerentals.R;
import com.google.android.material.imageview.ShapeableImageView;
import com.google.android.material.textfield.TextInputEditText;

public class CustomerProfileEditActivity extends AppCompatActivity {
    private static final int PICK_IMAGE_REQUEST = 98;
    private Bitmap image_to_store;
    UserClass userClass;
    private DatabaseHelper databaseHelper;
    int UserID;
    TextInputEditText EditCustomerFullName, EditCustomerEmail, EditCustomerPassword, EditCustomerConfirmPassword;
    ShapeableImageView UpdatingCustomerProfileImage;
    Button UpdateCustomerProfileButton;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_customer_profile_edit);

        databaseHelper = new DatabaseHelper(this);
        databaseHelper.OpenDB();
        Intent intent = getIntent();
        UserID = intent.getIntExtra("UserID",0);
        EditCustomerFullName = findViewById(R.id.full_name_EditTextFieldProfile);
        EditCustomerEmail=findViewById(R.id.emailEditTextFieldProfile);
        EditCustomerPassword=findViewById(R.id.passwordEditTextFieldProfile);
        EditCustomerConfirmPassword=findViewById(R.id.confirm_passwordEditTextFieldProfile);
        UpdatingCustomerProfileImage=(ShapeableImageView) findViewById(R.id.edit_customer_profile_picture);
        UpdateCustomerProfileButton=findViewById(R.id.editCustomerProfileButtonProfile);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        UpdatingCustomerProfileImage.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                selectImage();
            }
        });

        UpdateCustomerProfileButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                updateUser();
            }
        });
        setUserDetails();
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
                UpdatingCustomerProfileImage.setImageBitmap(image_to_store);
            }
        }catch(Exception e){
            Toast.makeText(getApplicationContext(), e.getMessage(), Toast.LENGTH_LONG).show();
        }
    }

    private void setUserDetails(){
        userClass = databaseHelper.getUserLogged(UserID);
        image_to_store = userClass.getProfileImage();
        UpdatingCustomerProfileImage.setImageBitmap(image_to_store);
        EditCustomerFullName.setText(userClass.getUserFullName());
        EditCustomerEmail.setText(userClass.getUserEmail());
        EditCustomerPassword.setText(userClass.getUserPassword());
        EditCustomerConfirmPassword.setText(userClass.getUserPassword());
    }

    private boolean areBitmapsEqual(Bitmap bitmap1, Bitmap bitmap2) {
        if (bitmap1 == null && bitmap2 == null) {
            return true; // Both are null, considered equal
        }
        if (bitmap1 == null || bitmap2 == null) {
            return false; // One is null and the other is not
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

    private void updateUser() {
        if (EditCustomerFullName.getText().toString().isEmpty() ||
                EditCustomerEmail.getText().toString().isEmpty() ||
                EditCustomerPassword.getText().toString().isEmpty() ||
                EditCustomerConfirmPassword.getText().toString().isEmpty() ||
                image_to_store == null) {

            Toast.makeText(this, "Please fill all the Fields!", Toast.LENGTH_LONG).show();
            return; // Exit the method
        }

        if (!isFullNameValid(EditCustomerFullName.getText().toString())) {
            Toast.makeText(getApplicationContext(), "Full name must consist of only letters and whitespaces", Toast.LENGTH_LONG).show();
            return; // Exit the method
        }

        if (EditCustomerPassword.getText().toString().length() < 5) {
            Toast.makeText(getApplicationContext(), "Password must have more than 5 characters", Toast.LENGTH_LONG).show();
            return; // Exit the method
        }

        if (!EditCustomerPassword.getText().toString().equals(EditCustomerConfirmPassword.getText().toString())) {
            Toast.makeText(getApplicationContext(), "Password and Confirm Password should match to each other", Toast.LENGTH_LONG).show();
            return; // Exit the method
        }

        if (!isEmailValid(EditCustomerEmail.getText().toString())) {
            Toast.makeText(getApplicationContext(), "Please use a valid Email address!", Toast.LENGTH_LONG).show();
            return; // Exit the method
        }

        if (databaseHelper.isUserEmailDuplicate(UserID, EditCustomerEmail.getText().toString())) {
            Toast.makeText(this, "Please Use a different Email!", Toast.LENGTH_SHORT).show();
            return; // Exit the method
        }

        if (EditCustomerFullName.getText().toString().equals(userClass.getUserFullName()) &&
                EditCustomerEmail.getText().toString().equals(userClass.getUserEmail()) &&
                EditCustomerPassword.getText().toString().equals(userClass.getUserPassword()) &&
                areBitmapsEqual(image_to_store, userClass.getProfileImage())) {

            Toast.makeText(CustomerProfileEditActivity.this, "Please Update at least One Field", Toast.LENGTH_SHORT).show();
            return; // Exit the method
        }

        // Proceed to update user details if all validations pass
        UserClass updatedUser = new UserClass(image_to_store,
                EditCustomerFullName.getText().toString(),
                EditCustomerEmail.getText().toString(),
                EditCustomerPassword.getText().toString());

        if (databaseHelper.updateUser(updatedUser, UserID)) {
            Toast.makeText(this, "Your Profile is Mended Successfully!", Toast.LENGTH_LONG).show();
            Intent intent = new Intent(CustomerProfileEditActivity.this, CustomerMainActivity.class);
            intent.putExtra("UserID", UserID);
            startActivity(intent);
        } else {
            Toast.makeText(this, "Profile Mending Failed!", Toast.LENGTH_LONG).show();
        }
    }

    private boolean isEmailValid(String email) {
        String emailRegex = "^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,6}$";
        return email.matches(emailRegex);
    }

    private boolean isFullNameValid(String fullName) {
        String fullNameRegex = "^[a-zA-Z\\s]+$";
        return fullName.matches(fullNameRegex);
    }
}
package com.example.citycyclerentals.MainInterfaces;

import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.net.Uri;
import android.os.Bundle;
import android.provider.MediaStore;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.TextPaint;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.citycyclerentals.Classes.UserClass;
import com.example.citycyclerentals.DatabasePackage.DatabaseHelper;
import com.example.citycyclerentals.MainActivity;
import com.example.citycyclerentals.R;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.imageview.ShapeableImageView;
import com.google.android.material.textfield.TextInputEditText;

import java.util.Objects;

public class RegisterActivity extends AppCompatActivity {

    private TextInputEditText FullNameTextField, EmailTextField, PasswordTextField, ConfirmPasswordTextField;
    ShapeableImageView UserProfilePicture;
    private Uri ImagePath;
    private Bitmap ImageToStore;
    private DatabaseHelper databaseHelper;
    private TextView SignInLink;
    private static final int PICK_IMAGE_REQUEST = 98;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_register);

        databaseHelper = new DatabaseHelper(this);
        databaseHelper.OpenDB();
        FullNameTextField = findViewById(R.id.full_name_EditTextField);
        EmailTextField = findViewById(R.id.emailEditTextField);
        PasswordTextField = findViewById(R.id.passwordEditTextField);
        ConfirmPasswordTextField = findViewById(R.id.confirm_passwordEditTextField);
        MaterialButton RegisteringButton = findViewById(R.id.registerButton);
        UserProfilePicture = findViewById(R.id.register_profile);
        SignInLink = findViewById(R.id.link_sign_in);
        makeSignInLinkClickable();

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        UserProfilePicture.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                selectImage();
            }
        });

        RegisteringButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                ValidateRegisteringUser();
            }
        });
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
                ImageToStore= MediaStore.Images.Media.getBitmap(getContentResolver(), image_path);
                UserProfilePicture.setImageBitmap(ImageToStore);
            }
        }catch(Exception e){
            Toast.makeText(getApplicationContext(), e.getMessage(), Toast.LENGTH_LONG).show();
        }
    }

    private void makeSignInLinkClickable() {
        String text = getString(R.string.already_have_an_account_sign_in);
        SpannableString spannableString = new SpannableString(text);
        ClickableSpan clickableSpan = new ClickableSpan() {
            @Override
            public void onClick(@NonNull View widget) {
                startActivity(new Intent(RegisterActivity.this, LoginActivity.class));
            }

            @Override
            public void updateDrawState(TextPaint ds) {
                super.updateDrawState(ds);
                ds.setUnderlineText(true);
                ds.setColor(Color.parseColor("#ff0000"));
            }
        };

        int startIndex = text.indexOf("Sign In");
        int endIndex = startIndex + "Sign In".length();
        spannableString.setSpan(clickableSpan, startIndex, endIndex, Spanned.SPAN_EXCLUSIVE_EXCLUSIVE);

        SignInLink.setText(spannableString);
        SignInLink.setMovementMethod(LinkMovementMethod.getInstance());
    }

    private void ValidateRegisteringUser() {

        if (Objects.requireNonNull(FullNameTextField.getText()).toString().isEmpty() || Objects.requireNonNull(EmailTextField.getText()).toString().isEmpty() || Objects.requireNonNull(PasswordTextField.getText()).toString().isEmpty() || Objects.requireNonNull(ConfirmPasswordTextField.getText()).toString().isEmpty() || ImageToStore==null) {
            Toast.makeText(getApplicationContext(), "Please Fill all the Fields!", Toast.LENGTH_LONG).show();
        }

        else if (!isFullNameValid(FullNameTextField.getText().toString())) {
            Toast.makeText(getApplicationContext(), "Full name must consist of only letters and whitespaces!", Toast.LENGTH_LONG).show();
        }

        else if (PasswordTextField.getText().toString().length() < 5) {
            Toast.makeText(getApplicationContext(), "Password must have more than 4 characters!", Toast.LENGTH_LONG).show();
        }

        else if (!PasswordTextField.getText().toString().equals(ConfirmPasswordTextField.getText().toString())) {
            Toast.makeText(getApplicationContext(), "Password and Confirm Password must be exactly equal!", Toast.LENGTH_LONG).show();
        }

        else if (!isEmailValid(EmailTextField.getText().toString())) {
            Toast.makeText(getApplicationContext(), "Please enter a valid Email address!", Toast.LENGTH_LONG).show();
        }

        else if (databaseHelper.CheckUserExists(EmailTextField.getText().toString())) {
            Toast.makeText(this, "Please Use a different Email!", Toast.LENGTH_LONG).show();
        } else {
            UserClass userClass = new UserClass(ImageToStore,FullNameTextField.getText().toString(),EmailTextField.getText().toString(),PasswordTextField.getText().toString());
            if (databaseHelper.RegisterUser(userClass)) {
                Toast.makeText(this, "Registration is Successful!", Toast.LENGTH_LONG).show();
                Intent intent = new Intent(RegisterActivity.this, LoginActivity.class);
                startActivity(intent);
            } else {
                Toast.makeText(this, "Registration Failed!", Toast.LENGTH_LONG).show();
            }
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

    @Override
    public void onBackPressed() {
        Intent intent = new Intent(RegisterActivity.this, MainActivity.class);
        intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
        startActivity(intent);
        finish();
    }
}
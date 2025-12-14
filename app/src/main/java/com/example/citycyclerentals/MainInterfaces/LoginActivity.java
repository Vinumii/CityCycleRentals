package com.example.citycyclerentals.MainInterfaces;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.TextPaint;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.citycyclerentals.AdminInterfaces.AdminMainActivity;
import com.example.citycyclerentals.Classes.UserClass;
import com.example.citycyclerentals.CustomerInterfaces.CustomerMainActivity;
import com.example.citycyclerentals.DatabasePackage.DatabaseHelper;
import com.example.citycyclerentals.MainActivity;
import com.example.citycyclerentals.R;
import com.google.android.material.textfield.TextInputEditText;

import java.util.Objects;

public class LoginActivity extends AppCompatActivity {

    private TextInputEditText EmailEditTextField, PasswordEditTextField;
    private TextView SignUpLink;
    private DatabaseHelper databaseHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_login);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        databaseHelper = new DatabaseHelper(this);
        databaseHelper.OpenDB();
        EmailEditTextField = findViewById(R.id.login_emailEditText);
        PasswordEditTextField = findViewById(R.id.login_passwordEditText);
        Button loginButton = findViewById(R.id.loginButton);
        SignUpLink = findViewById(R.id.link_sign_up);
        makeSignUpLinkClickable();

        loginButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {validateLoggingUser();}
        });
    }

    private void makeSignUpLinkClickable() {
        String text = getString(R.string.do_not_have_an_account_sign_up);
        SpannableString spannableString = new SpannableString(text);
        ClickableSpan clickableSpan = new ClickableSpan() {
            @Override
            public void onClick(@NonNull View widget) {
                startActivity(new Intent(LoginActivity.this, RegisterActivity.class));
            }

            @Override
            public void updateDrawState(@NonNull TextPaint ds) {
                super.updateDrawState(ds);
                ds.setUnderlineText(true);
                ds.setColor(Color.parseColor("#ff0000"));
            }
        };

        int startIndex = text.indexOf("Sign Up");
        int endIndex = startIndex + "Sign Up".length();
        spannableString.setSpan(clickableSpan, startIndex, endIndex, Spanned.SPAN_EXCLUSIVE_EXCLUSIVE);

        SignUpLink.setText(spannableString);
        SignUpLink.setMovementMethod(LinkMovementMethod.getInstance());
    }

    private void validateLoggingUser() {
        if(Objects.requireNonNull(EmailEditTextField.getText()).toString().isEmpty()|| Objects.requireNonNull(PasswordEditTextField.getText()).toString().isEmpty()){
            Toast.makeText(this, "Please Fill all the Fields!", Toast.LENGTH_LONG).show();
        } else if(EmailEditTextField.getText().toString().equals("admin@citycyclerentals.com")&&PasswordEditTextField.getText().toString().equals("12345")){
            Toast.makeText(this, "Admin Login is Successful!", Toast.LENGTH_LONG).show();
            Intent intent = new Intent(this, AdminMainActivity.class);
            startActivity(intent);
        }
        else{
            UserClass userClass = new UserClass(EmailEditTextField.getText().toString(), PasswordEditTextField.getText().toString());
            int UserID = databaseHelper.validateLogin(userClass);
            if(UserID!=0){
                Toast.makeText(this, "Login Successful!", Toast.LENGTH_LONG).show();
                Intent intent = new Intent(this, CustomerMainActivity.class);
                intent.putExtra("UserID", UserID);
                startActivity(intent);
            }
            else{
                Toast.makeText(this, "Login Failed!", Toast.LENGTH_LONG).show();
            }
        }
    }

    @Override
    public void onBackPressed() {
        Intent intent = new Intent(LoginActivity.this, MainActivity.class);
        intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
        startActivity(intent);
        finish();
    }
}
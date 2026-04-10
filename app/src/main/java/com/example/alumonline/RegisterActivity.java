package com.example.alumonline;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

public class RegisterActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.register);
        Button signUp = findViewById(R.id.register_button);
        signUp.setOnClickListener(V ->{

            EditText name = findViewById(R.id.full_name_input);
            EditText email = findViewById(R.id.email_input);
            EditText password = findViewById(R.id.password_input);
            EditText confirmPassword = findViewById(R.id.confirm_password_input);

            String nameData = name.getText().toString();
            String emailData = email.getText().toString();
            String passwordData = password.getText().toString();
            String confirmPasswordData = confirmPassword.getText().toString();

            if(nameData.isEmpty() && emailData.isEmpty() && passwordData.isEmpty() && confirmPasswordData.isEmpty()){
                Toast.makeText(this, "All fields are required", Toast.LENGTH_SHORT).show();
            }else{
                Intent redirectToLogin = new Intent(RegisterActivity.this, HomeActivity.class);
startActivity(redirectToLogin);
            }
        });

    }
}
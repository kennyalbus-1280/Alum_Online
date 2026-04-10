package com.example.alumonline;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

public class LoginActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.login);
        Button loginBtn = findViewById(R.id.login_button);
        loginBtn.setOnClickListener(View->{
            EditText email = findViewById(R.id.email_input);
            EditText password = findViewById(R.id.password_input);

            //fetching user data from the input form
            String emailData = email.getText().toString();
            String passwordData = password.getText().toString();

            // verifying data input
            if(emailData.isEmpty() && passwordData.isEmpty()){
                Toast.makeText(this, "All field are required",Toast.LENGTH_SHORT).show();
            }else{
                Intent homeRedirect = new Intent(LoginActivity.this, HomeActivity.class);
                startActivity(homeRedirect);
            }
        });

        // intent redirect to register page
        Intent RegRedirect = new Intent(LoginActivity.this, RegisterActivity.class);
        startActivity(RegRedirect);
        Toast.makeText(this, "welcome to SignUp page", Toast.LENGTH_SHORT).show();

    }
}
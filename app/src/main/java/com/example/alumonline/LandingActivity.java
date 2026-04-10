package com.example.alumonline;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

public class LandingActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.landingscreen);
        Button startBtn = findViewById(R.id.start);
        startBtn.setOnClickListener(View ->{
            Intent intent = new Intent(LandingActivity.this, LoginActivity.class);
           startActivity(intent);
        });

    }


    }

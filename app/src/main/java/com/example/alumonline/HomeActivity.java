package com.example.alumonline;

import android.content.Intent;
import android.os.Bundle;
import android.widget.LinearLayout;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

public class HomeActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.buyer_home);

        //electronics category
        LinearLayout electronics = findViewById(R.id.electron);
        electronics.setOnClickListener(View->{
            Intent electronicsCategory = new Intent(HomeActivity.this, ElectronicsActivity.class);
            startActivity(electronicsCategory);
        });


        //fashion category
        LinearLayout fashion = findViewById(R.id.fashion);
        fashion.setOnClickListener(View->{
            Intent fashionCategory = new Intent(HomeActivity.this, FashionActivity.class);
            startActivity(fashionCategory);
        });


        //home and decor category
        LinearLayout homeDecor = findViewById(R.id.decor);
        homeDecor.setOnClickListener(View->{
            Intent home_decorCategory = new Intent(HomeActivity.this, HomeDecorActivity.class);
            startActivity(home_decorCategory);
        });

        //body and beauty category
        LinearLayout body_Beauty = findViewById(R.id.beauty);
       body_Beauty.setOnClickListener(View->{
            Intent body_beautyCategory = new Intent(HomeActivity.this, BodyBeautyActivity.class);
            startActivity(body_beautyCategory);
        });
    }
}
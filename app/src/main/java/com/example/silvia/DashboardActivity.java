package com.example.silvia;

import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

public class DashboardActivity extends AppCompatActivity {

    Button btnInputData, btnLihatHasil;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dashboard);

        btnInputData = findViewById(R.id.btnInputData);
        btnLihatHasil = findViewById(R.id.btnLihatHasil);

        btnInputData.setOnClickListener(v -> startActivity(new Intent(this, InputDataActivity.class)));
        btnLihatHasil.setOnClickListener(v -> startActivity(new Intent(this, HasilKMeansActivity.class)));
    }
}

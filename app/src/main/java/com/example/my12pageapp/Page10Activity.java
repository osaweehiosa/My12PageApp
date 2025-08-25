package com.example.my12pageapp;

import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class Page10Activity extends AppCompatActivity {

    Button btnAction;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_page10);

        btnAction = findViewById(R.id.btn_action);
        btnAction.setOnClickListener(v -> Toast.makeText(Page10Activity.this, "Action on Page 10", Toast.LENGTH_SHORT).show());
    }
}

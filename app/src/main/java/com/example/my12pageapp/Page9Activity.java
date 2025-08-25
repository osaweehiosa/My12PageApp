package com.example.my12pageapp;

import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class Page9Activity extends AppCompatActivity {

    Button btnAction;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_page9);

        btnAction = findViewById(R.id.btn_action);
        btnAction.setOnClickListener(v -> Toast.makeText(Page9Activity.this, "Action on Page 9", Toast.LENGTH_SHORT).show());
    }
}

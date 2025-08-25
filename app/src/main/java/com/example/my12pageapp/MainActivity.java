package com.example.my12pageapp;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    Button[] pageButtons = new Button[12];

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Buttons 1..12
        pageButtons[0] = findViewById(R.id.btn_page1);
        pageButtons[1] = findViewById(R.id.btn_page2);
        pageButtons[2] = findViewById(R.id.btn_page3);
        pageButtons[3] = findViewById(R.id.btn_page4);
        pageButtons[4] = findViewById(R.id.btn_page5);
        pageButtons[5] = findViewById(R.id.btn_page6);
        pageButtons[6] = findViewById(R.id.btn_page7);
        pageButtons[7] = findViewById(R.id.btn_page8);
        pageButtons[8] = findViewById(R.id.btn_page9);
        pageButtons[9] = findViewById(R.id.btn_page10);
        pageButtons[10] = findViewById(R.id.btn_page11);
        pageButtons[11] = findViewById(R.id.btn_page12);

        // Set listeners
        pageButtons[0].setOnClickListener(v -> openPage(1));
        pageButtons[1].setOnClickListener(v -> openPage(2));
        pageButtons[2].setOnClickListener(v -> openPage(3));
        pageButtons[3].setOnClickListener(v -> openPage(4));
        pageButtons[4].setOnClickListener(v -> openPage(5));
        pageButtons[5].setOnClickListener(v -> openPage(6));
        pageButtons[6].setOnClickListener(v -> openPage(7));
        pageButtons[7].setOnClickListener(v -> openPage(8));
        pageButtons[8].setOnClickListener(v -> openPage(9));
        pageButtons[9].setOnClickListener(v -> openPage(10));
        pageButtons[10].setOnClickListener(v -> openPage(11));
        pageButtons[11].setOnClickListener(v -> openPage(12));
    }

    private void openPage(int n) {
        Intent i;
        switch (n) {
            case 1: i = new Intent(this, Page1Activity.class); break;
            case 2: i = new Intent(this, Page2Activity.class); break;
            case 3: i = new Intent(this, Page3Activity.class); break;
            case 4: i = new Intent(this, Page4Activity.class); break;
            case 5: i = new Intent(this, Page5Activity.class); break;
            case 6: i = new Intent(this, Page6Activity.class); break;
            case 7: i = new Intent(this, Page7Activity.class); break;
            case 8: i = new Intent(this, Page8Activity.class); break;
            case 9: i = new Intent(this, Page9Activity.class); break;
            case 10: i = new Intent(this, Page10Activity.class); break;
            case 11: i = new Intent(this, Page11Activity.class); break;
            case 12: i = new Intent(this, Page12Activity.class); break;
            default: return;
        }
        startActivity(i);
    }
}

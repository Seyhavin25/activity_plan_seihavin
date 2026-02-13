package com.example.activity_practice1;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    TextView editTextName;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        // 1. We use the CORRECT onCreate (only one parameter)
        super.onCreate(savedInstanceState);

        // 2. Connect the layout
        setContentView(R.layout.test);

        // 3. Find the text view

    }
}
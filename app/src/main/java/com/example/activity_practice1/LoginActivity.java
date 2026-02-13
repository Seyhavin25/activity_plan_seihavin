package com.example.activity_practice1;

import android.content.Intent;
import android.os.Bundle;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import com.example.activity_practice1.databinding.Practice1Binding;

public class LoginActivity extends AppCompatActivity {
    Practice1Binding binding;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = Practice1Binding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());
        binding.started.setOnClickListener(v -> {
            Intent intent = new Intent(this, MainActivity.class);


            startActivity(intent);
        });
    }

    @Override
    protected void onStart() {
        super.onStart();
    }

    @Override
    protected void onResume() { super.onResume(); }

    @Override
    protected void onRestart() { super.onRestart(); }

    @Override
    protected void onPause() { super.onPause(); }

    @Override
    protected void onStop() { super.onStop(); }

    @Override
    protected void onDestroy() { super.onDestroy(); }
}
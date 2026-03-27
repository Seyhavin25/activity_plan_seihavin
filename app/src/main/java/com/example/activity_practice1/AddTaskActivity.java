package com.example.activity_practice1;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class AddTaskActivity extends AppCompatActivity {

    private EditText editTextName, editTextDescription;
    private Button btnSaveTask;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.add_task);

        editTextName = findViewById(R.id.editTextText3);        // Name
        editTextDescription = findViewById(R.id.editTextText2); // Description
        btnSaveTask = findViewById(R.id.button3);

        // ✅ This was missing! — call saveTask when button clicked
        btnSaveTask.setOnClickListener(v -> saveTask());
    }

    private void saveTask() {
        String name = editTextName.getText().toString().trim();
        String description = editTextDescription.getText().toString().trim();

        if (name.isEmpty()) {
            editTextName.setError("Name is required");
            return;
        }

        SharedPreferences sharedPreferences = getSharedPreferences("TaskPrefs", MODE_PRIVATE);
        SharedPreferences.Editor editor = sharedPreferences.edit();
        editor.putString("task_name", name);
        editor.putString("task_description", description);
        editor.apply();

        Toast.makeText(this, "Task saved!", Toast.LENGTH_SHORT).show();
        finish();
    }
}
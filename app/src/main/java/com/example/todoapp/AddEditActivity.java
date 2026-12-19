package com.example.todoapp;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class AddEditActivity extends AppCompatActivity {

    EditText etTitle, etDescription;
    Button btnSave, btnDelete;
    TextView tvHeading;
    DatabaseHelper dbHelper;

    int taskId = -1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_edit);

        etTitle = findViewById(R.id.etTitle);
        etDescription = findViewById(R.id.etDescription);
        btnSave = findViewById(R.id.btnSave);
        btnDelete = findViewById(R.id.btnDelete);
        tvHeading = findViewById(R.id.tvHeading);
        dbHelper = new DatabaseHelper(this);

        taskId = getIntent().getIntExtra("id", -1);

        if (taskId != -1) {
            tvHeading.setText("Edit Task");
            etTitle.setText(getIntent().getStringExtra("title"));
            etDescription.setText(getIntent().getStringExtra("description"));
        } else {
            btnDelete.setVisibility(View.GONE);
        }

        btnSave.setOnClickListener(v -> saveTask());

        btnDelete.setOnClickListener(v -> {
            dbHelper.deleteTask(taskId);
            Toast.makeText(this, "Task deleted", Toast.LENGTH_SHORT).show();
            finish();
        });
    }

    private void saveTask() {
        String title = etTitle.getText().toString().trim();
        String desc = etDescription.getText().toString().trim();

        if (title.isEmpty()) {
            etTitle.setError("Title is required");
            return;
        }

        if (taskId == -1) {
            dbHelper.addTask(title, desc);
            Toast.makeText(this, "Task added", Toast.LENGTH_SHORT).show();
        } else {
            dbHelper.updateTask(taskId, title, desc);
            Toast.makeText(this, "Task updated", Toast.LENGTH_SHORT).show();
        }
        finish();
    }
}
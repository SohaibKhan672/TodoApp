package com.example.todoapp;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ListView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    ListView listView;
    Button btnAdd;
    TextView tvEmpty;
    ArrayList<Task> taskList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        listView = findViewById(R.id.listView);
        btnAdd = findViewById(R.id.btnAdd);
        tvEmpty = findViewById(R.id.tvEmpty);

        taskList = new ArrayList<>();
        taskList.add(new Task(1, "Buy groceries", "Milk, eggs, bread"));
        taskList.add(new Task(2, "Finish project", "Complete the mobile app"));
        taskList.add(new Task(3, "Call friend", "Ask about the assignment"));

        ArrayAdapter<Task> adapter = new ArrayAdapter<>(
                this, android.R.layout.simple_list_item_1, taskList);
        listView.setAdapter(adapter);

        if (taskList.isEmpty()) {
            tvEmpty.setVisibility(View.VISIBLE);
        } else {
            tvEmpty.setVisibility(View.GONE);
        }

        btnAdd.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, AddEditActivity.class);
            startActivity(intent);
        });

        listView.setOnItemClickListener((parent, view, position, id) -> {
            Task task = taskList.get(position);
            Intent intent = new Intent(MainActivity.this, AddEditActivity.class);
            intent.putExtra("id", task.getId());
            intent.putExtra("title", task.getTitle());
            intent.putExtra("description", task.getDescription());
            startActivity(intent);
        });
    }
}
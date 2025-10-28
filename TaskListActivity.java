package com.example.personalorganizer;

import android.content.Intent;
import android.os.Bundle;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class TaskListActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_task_list);

        LinearLayout container = findViewById(R.id.taskContainer);
        for (int i = 0; i < TaskStorage.tasks.size(); i++) {
            Task task = TaskStorage.tasks.get(i);
            TextView tv = new TextView(this);
            tv.setText(task.title);
            int finalI = i;
            tv.setOnClickListener(v -> {
                Intent intent = new Intent(this, TaskDetailActivity.class);
                intent.putExtra("index", finalI);
                startActivity(intent);
            });
            container.addView(tv);
        }
    }
}

package com.example.personalorganizer;

import android.os.Bundle;
import android.view.View;
import android.webkit.WebView;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class TaskDetailActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_task_detail);

        int index = getIntent().getIntExtra("index", -1);
        Task task = TaskStorage.tasks.get(index);

        TextView tv = findViewById(R.id.textDetail);
        tv.setText("Title: " + task.title + "\n\nDescription: " + task.description);

        Button btnTips = findViewById(R.id.btnTips);
        WebView web = findViewById(R.id.webTips);

        btnTips.setOnClickListener(v -> {
            web.setVisibility(View.VISIBLE);
            web.loadUrl("https://lifehacker.com/tag/productivity");
        });
    }
}

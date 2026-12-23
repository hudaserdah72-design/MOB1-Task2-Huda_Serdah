package com.example.courseslist;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.RecyclerView;

import java.util.Arrays;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets bars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(bars.left, bars.top, bars.right, bars.bottom);
            return insets;
        });

        List<Topic> topics = Arrays.asList(
                new Topic("Architecture", 58, R.drawable.architecture),
                new Topic("Automotive", 30, R.drawable.automotive),
                new Topic("Biology", 90, R.drawable.biology),
                new Topic("Crafts", 121, R.drawable.crafts),
                new Topic("Business", 78, R.drawable.business),
                new Topic("Culinary", 118, R.drawable.culinary),
                new Topic("Design", 423, R.drawable.design),
                new Topic("Ecology", 28, R.drawable.ecology),
                new Topic("Engineering", 67, R.drawable.engineering),
                new Topic("Fashion", 92, R.drawable.fashion),
                new Topic("Finance", 100, R.drawable.finance),
                new Topic("Film", 165, R.drawable.film),
                new Topic("Gaming", 37, R.drawable.gaming),
                new Topic("Geology", 290, R.drawable.geology)
        );

        RecyclerView list = findViewById(R.id.topicList);
        list.setAdapter(new TopicAdapter(topics));
    }
}
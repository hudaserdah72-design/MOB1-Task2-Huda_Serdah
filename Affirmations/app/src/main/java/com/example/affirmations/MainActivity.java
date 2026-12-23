package com.example.affirmations;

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

        List<Affirmation> items = Arrays.asList(
                new Affirmation(R.string.affirmation1, R.drawable.image1),
                new Affirmation(R.string.affirmation2, R.drawable.image2),
                new Affirmation(R.string.affirmation3, R.drawable.image3),
                new Affirmation(R.string.affirmation4, R.drawable.image4),
                new Affirmation(R.string.affirmation5, R.drawable.image5),
                new Affirmation(R.string.affirmation6, R.drawable.image6),
                new Affirmation(R.string.affirmation7, R.drawable.image7),
                new Affirmation(R.string.affirmation8, R.drawable.image8),
                new Affirmation(R.string.affirmation9, R.drawable.image9),
                new Affirmation(R.string.affirmation10, R.drawable.image10)
        );

        RecyclerView list = findViewById(R.id.main);
        list.setAdapter(new AffirmationAdapter(items));
    }
}
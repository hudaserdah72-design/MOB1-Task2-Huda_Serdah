package com.example.lemonade;

import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.Random;

public class MainActivity extends AppCompatActivity {

    private final Random random = new Random();
    private ImageView lemonImage;
    private TextView instructionText;
    private int step = 1;
    private int tapsLeft = 0;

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

        lemonImage = findViewById(R.id.lemonImage);
        instructionText = findViewById(R.id.instructionText);

        if (savedInstanceState != null) {
            step = savedInstanceState.getInt("step", 1);
            tapsLeft = savedInstanceState.getInt("tapsLeft", 0);
        }
        updateUi();

        lemonImage.setOnClickListener(v -> nextStep());
    }

    private void nextStep() {
        if (step == 1) {
            step = 2;
            tapsLeft = random.nextInt(3) + 2; // 2 to 4
        } else if (step == 2) {
            tapsLeft--;
            if (tapsLeft == 0) step = 3;
        } else if (step == 3) {
            step = 4;
        } else {
            step = 1;
        }
        updateUi();
    }

    private void updateUi() {
        int image;
        int text;
        if (step == 1) {
            image = R.drawable.lemon_tree;
            text = R.string.step_tree;
        } else if (step == 2) {
            image = R.drawable.lemon_squeeze;
            text = R.string.step_squeeze;
        } else if (step == 3) {
            image = R.drawable.lemon_drink;
            text = R.string.step_drink;
        } else {
            image = R.drawable.lemon_restart;
            text = R.string.step_restart;
        }
        lemonImage.setImageResource(image);
        lemonImage.setContentDescription(getString(text));
        instructionText.setText(text);
    }

    @Override
    protected void onSaveInstanceState(Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putInt("step", step);
        outState.putInt("tapsLeft", tapsLeft);
    }
}
package com.example.diceroller;

import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.Random;

public class MainActivity extends AppCompatActivity {

    private final int[] diceImages = {
            R.drawable.dice_1, R.drawable.dice_2, R.drawable.dice_3,
            R.drawable.dice_4, R.drawable.dice_5, R.drawable.dice_6
    };
    private final Random random = new Random();
    private ImageView diceImage;
    private int result = 1;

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

        diceImage = findViewById(R.id.diceImage);
        Button rollButton = findViewById(R.id.rollButton);

        if (savedInstanceState != null) {
            result = savedInstanceState.getInt("result", 1);
        }
        showDice();

        rollButton.setOnClickListener(v -> {
            result = random.nextInt(6) + 1; // 1 to 6
            showDice();
        });
    }

    private void showDice() {
        diceImage.setImageResource(diceImages[result - 1]);
        diceImage.setContentDescription(getString(R.string.dice_description, result));
    }

    @Override
    protected void onSaveInstanceState(Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putInt("result", result);
    }
}
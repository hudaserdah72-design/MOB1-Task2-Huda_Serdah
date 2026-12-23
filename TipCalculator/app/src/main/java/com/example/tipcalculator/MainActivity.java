package com.example.tipcalculator;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.materialswitch.MaterialSwitch;

import java.text.NumberFormat;
import java.util.Locale;

public class MainActivity extends AppCompatActivity {

    private EditText billInput, percentInput;
    private MaterialSwitch roundSwitch;
    private TextView resultText;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets bars = insets.getInsets(WindowInsetsCompat.Type.systemBars()
                    | WindowInsetsCompat.Type.ime());
            v.setPadding(bars.left, bars.top, bars.right, bars.bottom);
            return insets;
        });

        billInput = findViewById(R.id.billInput);
        percentInput = findViewById(R.id.percentInput);
        roundSwitch = findViewById(R.id.roundSwitch);
        resultText = findViewById(R.id.resultText);

        TextWatcher watcher = new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) { }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) { }

            @Override
            public void afterTextChanged(Editable s) {
                calculateTip();
            }
        };

        billInput.addTextChangedListener(watcher);
        percentInput.addTextChangedListener(watcher);
        roundSwitch.setOnCheckedChangeListener((button, isChecked) -> calculateTip());
    }

    @Override
    protected void onResume() {
        super.onResume();
        calculateTip();
    }

    private void calculateTip() {
        double tip = parse(billInput) * parse(percentInput) / 100;
        if (roundSwitch.isChecked()) {
            tip = Math.ceil(tip);
        }
        String formatted = NumberFormat.getCurrencyInstance(Locale.US).format(tip);
        resultText.setText(getString(R.string.tip_amount, formatted));
    }

    private double parse(EditText input) {
        try {
            return Double.parseDouble(input.getText().toString());
        } catch (NumberFormatException e) {
            return 0;
        }
    }
}
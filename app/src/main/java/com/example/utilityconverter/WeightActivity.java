package com.example.utilityconverter;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;
import android.widget.Button;

import com.google.android.material.button.MaterialButton;

import androidx.appcompat.app.AppCompatActivity;

public class WeightActivity extends AppCompatActivity {

    EditText inputWeight;
    Spinner spinnerFrom, spinnerTo;
    Button btnConvert;
    TextView txtResult;

    String[] weightUnits = {

            "Milligram (mg)",
            "Centigram (cg)",
            "Decigram (dg)",
            "Gram (g)",
            "Dekagram (dag)",
            "Hectogram (hg)",
            "Kilogram (kg)",
            "Metric Ton (t)",

            "Ounce (oz)",
            "Pound (lb)",
            "Stone (st)",
            "US Ton (ton)",

            "Microgram (µg)",
            "Nanogram (ng)",

            "Carat (ct)",
            "Grain (gr)",

            "Tola",
            "Masha",
            "Ratti"

    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_weight);

        inputWeight = findViewById(R.id.inputWeight);
        spinnerFrom = findViewById(R.id.spinnerWeightFrom);
        spinnerTo = findViewById(R.id.spinnerWeightTo);
        btnConvert = findViewById(R.id.btnConvertWeight);
        txtResult = findViewById(R.id.txtWeightResult);

        ArrayAdapter<String> adapter =
                new ArrayAdapter<>(
                        this,
                        android.R.layout.simple_spinner_dropdown_item,
                        weightUnits
                );

        spinnerFrom.setAdapter(adapter);
        spinnerTo.setAdapter(adapter);
        btnConvert.setAlpha(0f);

        btnConvert.animate()
                .alpha(1f)
                .translationY(0)
                .setDuration(1200);

        btnConvert.setOnClickListener(v -> {

            String input =
                    inputWeight.getText().toString();

            if (input.isEmpty()) {

                Toast.makeText(
                        this,
                        "Enter Weight",
                        Toast.LENGTH_SHORT
                ).show();

                return;
            }

            double value =
                    Double.parseDouble(input);

            String from =
                    spinnerFrom.getSelectedItem().toString();

            String to =
                    spinnerTo.getSelectedItem().toString();

            double result =
                    convertWeight(value, from, to);

            txtResult.setText(
                    String.format(
                            "%.4f %s",
                            result,
                            to
                    )

            );

            txtResult.setAlpha(0f);

            txtResult.animate()
                    .alpha(1f)
                    .setDuration(800);

        });
    }

    private double convertWeight(
            double value,
            String from,
            String to
    ) {

        // Convert everything to KG first

        double kg = 0;

        switch (from) {

            case "Milligram (mg)":
                kg = value / 1000000;
                break;

            case "Centigram (cg)":
                kg = value / 100000;
                break;

            case "Decigram (dg)":
                kg = value / 10000;
                break;

            case "Gram (g)":
                kg = value / 1000;
                break;

            case "Dekagram (dag)":
                kg = value / 100;
                break;

            case "Hectogram (hg)":
                kg = value / 10;
                break;

            case "Kilogram (kg)":
                kg = value;
                break;

            case "Metric Ton (t)":
                kg = value * 1000;
                break;

            case "Ounce (oz)":
                kg = value * 0.0283495;
                break;

            case "Pound (lb)":
                kg = value * 0.453592;
                break;

            case "Stone (st)":
                kg = value * 6.35029;
                break;

            case "US Ton (ton)":
                kg = value * 907.185;
                break;

            case "Microgram (µg)":
                kg = value / 1000000000;
                break;

            case "Nanogram (ng)":
                kg = value / 1000000000000L;
                break;

            case "Carat (ct)":
                kg = value * 0.0002;
                break;

            case "Grain (gr)":
                kg = value * 0.0000647989;
                break;

            case "Tola":
                kg = value * 0.0116638;
                break;

            case "Masha":
                kg = value * 0.000971983;
                break;

            case "Ratti":
                kg = value * 0.000121498;
                break;
        }

        // Convert KG to target unit

        switch (to) {

            case "Milligram (mg)":
                return kg * 1000000;

            case "Centigram (cg)":
                return kg * 100000;

            case "Decigram (dg)":
                return kg * 10000;

            case "Gram (g)":
                return kg * 1000;

            case "Dekagram (dag)":
                return kg * 100;

            case "Hectogram (hg)":
                return kg * 10;

            case "Kilogram (kg)":
                return kg;

            case "Metric Ton (t)":
                return kg / 1000;

            case "Ounce (oz)":
                return kg / 0.0283495;

            case "Pound (lb)":
                return kg / 0.453592;

            case "Stone (st)":
                return kg / 6.35029;

            case "US Ton (ton)":
                return kg / 907.185;

            case "Microgram (µg)":
                return kg * 1000000000;

            case "Nanogram (ng)":
                return kg * 1000000000000L;

            case "Carat (ct)":
                return kg / 0.0002;

            case "Grain (gr)":
                return kg / 0.0000647989;

            case "Tola":
                return kg / 0.0116638;

            case "Masha":
                return kg / 0.000971983;

            case "Ratti":
                return kg / 0.000121498;
        }

        return 0;
    }
}
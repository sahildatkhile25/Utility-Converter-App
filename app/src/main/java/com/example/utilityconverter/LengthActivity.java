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

public class LengthActivity extends AppCompatActivity {

    EditText inputLength;
    Spinner spinnerFrom, spinnerTo;
    Button btnConvert;
    TextView txtResult;

    String[] lengthUnits = {

            "Millimeter (mm)",
            "Centimeter (cm)",
            "Meter (m)",
            "Kilometer (km)",

            "Inch (in)",
            "Foot (ft)",
            "Yard (yd)",
            "Mile (mi)",

            "Micrometer (µm)",
            "Nanometer (nm)",

            "Nautical Mile (nmi)",

            "Decimeter (dm)",
            "Dekameter (dam)",
            "Hectometer (hm)",

            "Picometer (pm)",

            "Furlong",
            "Chain",
            "Rod",
            "Fathom",

            "Light Year",
            "Astronomical Unit (AU)",
            "Parsec",

            "Hand",
            "Cubit"

    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_length);

        inputLength = findViewById(R.id.inputLength);
        spinnerFrom = findViewById(R.id.spinnerLengthFrom);
        spinnerTo = findViewById(R.id.spinnerLengthTo);
        btnConvert = findViewById(R.id.btnConvertLength);
        txtResult = findViewById(R.id.txtLengthResult);

        ArrayAdapter<String> adapter =
                new ArrayAdapter<>(
                        this,
                        android.R.layout.simple_spinner_dropdown_item,
                        lengthUnits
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
                    inputLength.getText().toString();

            if (input.isEmpty()) {

                Toast.makeText(
                        this,
                        "Enter Length",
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
                    convertLength(value, from, to);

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

    private double convertLength(
            double value,
            String from,
            String to
    ) {

        // Convert everything to meters first

        double meter = 0;

        switch (from) {

            case "Millimeter (mm)":
                meter = value / 1000;
                break;

            case "Centimeter (cm)":
                meter = value / 100;
                break;

            case "Meter (m)":
                meter = value;
                break;

            case "Kilometer (km)":
                meter = value * 1000;
                break;

            case "Inch (in)":
                meter = value * 0.0254;
                break;

            case "Foot (ft)":
                meter = value * 0.3048;
                break;

            case "Yard (yd)":
                meter = value * 0.9144;
                break;

            case "Mile (mi)":
                meter = value * 1609.34;
                break;

            case "Micrometer (µm)":
                meter = value / 1000000;
                break;

            case "Nanometer (nm)":
                meter = value / 1000000000;
                break;

            case "Nautical Mile (nmi)":
                meter = value * 1852;
                break;

            case "Decimeter (dm)":
                meter = value / 10;
                break;

            case "Dekameter (dam)":
                meter = value * 10;
                break;

            case "Hectometer (hm)":
                meter = value * 100;
                break;

            case "Picometer (pm)":
                meter = value / 1000000000000L;
                break;

            case "Furlong":
                meter = value * 201.168;
                break;

            case "Chain":
                meter = value * 20.1168;
                break;

            case "Rod":
                meter = value * 5.0292;
                break;

            case "Fathom":
                meter = value * 1.8288;
                break;

            case "Light Year":
                meter = value * 9.461e+15;
                break;

            case "Astronomical Unit (AU)":
                meter = value * 1.496e+11;
                break;

            case "Parsec":
                meter = value * 3.086e+16;
                break;

            case "Hand":
                meter = value * 0.1016;
                break;

            case "Cubit":
                meter = value * 0.4572;
                break;
        }

        // Convert meter to target unit

        switch (to) {

            case "Millimeter (mm)":
                return meter * 1000;

            case "Centimeter (cm)":
                return meter * 100;

            case "Meter (m)":
                return meter;

            case "Kilometer (km)":
                return meter / 1000;

            case "Inch (in)":
                return meter / 0.0254;

            case "Foot (ft)":
                return meter / 0.3048;

            case "Yard (yd)":
                return meter / 0.9144;

            case "Mile (mi)":
                return meter / 1609.34;

            case "Micrometer (µm)":
                return meter * 1000000;

            case "Nanometer (nm)":
                return meter * 1000000000;

            case "Nautical Mile (nmi)":
                return meter / 1852;

            case "Decimeter (dm)":
                return meter * 10;

            case "Dekameter (dam)":
                return meter / 10;

            case "Hectometer (hm)":
                return meter / 100;

            case "Picometer (pm)":
                return meter * 1000000000000L;

            case "Furlong":
                return meter / 201.168;

            case "Chain":
                return meter / 20.1168;

            case "Rod":
                return meter / 5.0292;

            case "Fathom":
                return meter / 1.8288;

            case "Light Year":
                return meter / 9.461e+15;

            case "Astronomical Unit (AU)":
                return meter / 1.496e+11;

            case "Parsec":
                return meter / 3.086e+16;

            case "Hand":
                return meter / 0.1016;

            case "Cubit":
                return meter / 0.4572;
        }

        return 0;
    }
}
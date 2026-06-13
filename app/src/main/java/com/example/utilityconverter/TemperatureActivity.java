package com.example.utilityconverter;

import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class TemperatureActivity extends AppCompatActivity {

    EditText inputTemperature;
    Spinner spinnerFrom, spinnerTo;
    Button btnConvert;
    TextView txtResult;

    String[] temperatureUnits = {
            "Celsius",
            "Fahrenheit",
            "Kelvin"
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_temperature);

        // Initialize Views
        inputTemperature = findViewById(R.id.inputTemperature);
        spinnerFrom = findViewById(R.id.spinnerFrom);
        spinnerTo = findViewById(R.id.spinnerTo);
        btnConvert = findViewById(R.id.btnConvertTemperature);
        txtResult = findViewById(R.id.txtTemperatureResult);

        // Spinner Adapter
        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_dropdown_item,
                temperatureUnits
        );

        spinnerFrom.setAdapter(adapter);
        spinnerTo.setAdapter(adapter);

        btnConvert.setAlpha(0f);

        btnConvert.animate()
                .alpha(1f)
                .translationY(0)
                .setDuration(1200);

        // Button Click
        btnConvert.setOnClickListener(new View.OnClickListener() {

            @Override
            public void onClick(View view) {

                String input = inputTemperature.getText().toString();

                if (input.isEmpty()) {
                    Toast.makeText(
                            TemperatureActivity.this,
                            "Please enter temperature",
                            Toast.LENGTH_SHORT
                    ).show();
                    return;
                }

                double value = Double.parseDouble(input);

                String from = spinnerFrom.getSelectedItem().toString();
                String to = spinnerTo.getSelectedItem().toString();

                double result = convertTemperature(value, from, to);

                txtResult.setText("Converted Value: " + result);
            }
        });
    }

    private double convertTemperature(double value,
                                      String from,
                                      String to) {

        // Same Unit
        if (from.equals(to)) {
            return value;
        }

        // Celsius to Fahrenheit
        if (from.equals("Celsius")
                && to.equals("Fahrenheit")) {

            return (value * 9 / 5) + 32;
        }

        // Fahrenheit to Celsius
        if (from.equals("Fahrenheit")
                && to.equals("Celsius")) {

            return (value - 32) * 5 / 9;
        }

        // Celsius to Kelvin
        if (from.equals("Celsius")
                && to.equals("Kelvin")) {

            return value + 273.15;
        }

        // Kelvin to Celsius
        if (from.equals("Kelvin")
                && to.equals("Celsius")) {

            return value - 273.15;
        }

        // Fahrenheit to Kelvin
        if (from.equals("Fahrenheit")
                && to.equals("Kelvin")) {

            return ((value - 32) * 5 / 9) + 273.15;
        }

        // Kelvin to Fahrenheit
        if (from.equals("Kelvin")
                && to.equals("Fahrenheit")) {

            return ((value - 273.15) * 9 / 5) + 32;
        }

        return 0;
    }
}
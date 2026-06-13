package com.example.utilityconverter;

import android.content.Intent;
import android.os.Bundle;
import android.widget.LinearLayout;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    LinearLayout cardCurrency,
            cardLength,
            cardWeight,
            cardTemperature;

    @Override
    protected void onCreate(Bundle savedInstanceState) {

        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_main);

        // INITIALIZE CARDS

        cardCurrency =
                findViewById(R.id.cardCurrency);

        cardLength =
                findViewById(R.id.cardLength);

        cardWeight =
                findViewById(R.id.cardWeight);

        cardTemperature =
                findViewById(R.id.cardTemperature);

        // CLICK EVENTS

        cardCurrency.setOnClickListener(v -> {

            startActivity(
                    new Intent(
                            MainActivity.this,
                            CurrencyActivity.class
                    )
            );

        });

        cardLength.setOnClickListener(v -> {

            startActivity(
                    new Intent(
                            MainActivity.this,
                            LengthActivity.class
                    )
            );

        });

        cardWeight.setOnClickListener(v -> {

            startActivity(
                    new Intent(
                            MainActivity.this,
                            WeightActivity.class
                    )
            );

        });

        cardTemperature.setOnClickListener(v -> {

            startActivity(
                    new Intent(
                            MainActivity.this,
                            TemperatureActivity.class
                    )
            );

        });

        // SIMPLE ENTRY ANIMATION

        animateCards(cardCurrency, 0);

        animateCards(cardLength, 200);

        animateCards(cardWeight, 400);

        animateCards(cardTemperature, 600);
    }

    private void animateCards(
            LinearLayout card,
            int delay
    ) {

        card.setAlpha(0f);

        card.setTranslationY(100);

        card.animate()
                .alpha(1f)
                .translationY(0)
                .setStartDelay(delay)
                .setDuration(800);
    }
}
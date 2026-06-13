package com.example.utilityconverter;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.AutoCompleteTextView;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.toolbox.JsonObjectRequest;
import com.android.volley.toolbox.Volley;

import org.json.JSONObject;

public class CurrencyActivity extends AppCompatActivity {

    EditText inputAmount;

    AutoCompleteTextView autoFrom, autoTo;

    Button btnConvertCurrency;

    TextView txtCurrencyResult;

    String[] currencies = {

            "AED - UAE Dirham",
            "AFN - Afghan Afghani",
            "ALL - Albanian Lek",
            "AMD - Armenian Dram",
            "ANG - Netherlands Antillean Guilder",
            "AOA - Angolan Kwanza",
            "ARS - Argentine Peso",
            "AUD - Australian Dollar",
            "AWG - Aruban Florin",
            "AZN - Azerbaijani Manat",

            "BAM - Bosnia-Herzegovina Mark",
            "BBD - Barbadian Dollar",
            "BDT - Bangladeshi Taka",
            "BGN - Bulgarian Lev",
            "BHD - Bahraini Dinar",
            "BIF - Burundian Franc",
            "BMD - Bermudan Dollar",
            "BND - Brunei Dollar",
            "BOB - Bolivian Boliviano",
            "BRL - Brazilian Real",

            "BSD - Bahamian Dollar",
            "BTN - Bhutanese Ngultrum",
            "BWP - Botswana Pula",
            "BYN - Belarusian Ruble",
            "BZD - Belize Dollar",

            "CAD - Canadian Dollar",
            "CDF - Congolese Franc",
            "CHF - Swiss Franc",
            "CLP - Chilean Peso",
            "CNY - Chinese Yuan",
            "COP - Colombian Peso",
            "CRC - Costa Rican Colon",
            "CUP - Cuban Peso",
            "CZK - Czech Koruna",

            "DJF - Djiboutian Franc",
            "DKK - Danish Krone",
            "DOP - Dominican Peso",
            "DZD - Algerian Dinar",

            "EGP - Egyptian Pound",
            "ERN - Eritrean Nakfa",
            "ETB - Ethiopian Birr",
            "EUR - Euro",

            "FJD - Fijian Dollar",

            "GBP - British Pound",
            "GEL - Georgian Lari",
            "GHS - Ghanaian Cedi",
            "GIP - Gibraltar Pound",
            "GMD - Gambian Dalasi",
            "GNF - Guinean Franc",
            "GTQ - Guatemalan Quetzal",
            "GYD - Guyanese Dollar",

            "HKD - Hong Kong Dollar",
            "HNL - Honduran Lempira",
            "HRK - Croatian Kuna",
            "HTG - Haitian Gourde",
            "HUF - Hungarian Forint",

            "IDR - Indonesian Rupiah",
            "ILS - Israeli Shekel",
            "INR - Indian Rupee",
            "IQD - Iraqi Dinar",
            "IRR - Iranian Rial",
            "ISK - Icelandic Krona",

            "JMD - Jamaican Dollar",
            "JOD - Jordanian Dinar",
            "JPY - Japanese Yen",

            "KES - Kenyan Shilling",
            "KGS - Kyrgyzstani Som",
            "KHR - Cambodian Riel",
            "KMF - Comorian Franc",
            "KPW - North Korean Won",
            "KRW - South Korean Won",
            "KWD - Kuwaiti Dinar",
            "KYD - Cayman Islands Dollar",
            "KZT - Kazakhstani Tenge",

            "LAK - Lao Kip",
            "LBP - Lebanese Pound",
            "LKR - Sri Lankan Rupee",
            "LRD - Liberian Dollar",
            "LSL - Lesotho Loti",
            "LYD - Libyan Dinar",

            "MAD - Moroccan Dirham",
            "MDL - Moldovan Leu",
            "MGA - Malagasy Ariary",
            "MKD - Macedonian Denar",
            "MMK - Myanmar Kyat",
            "MNT - Mongolian Tugrik",
            "MOP - Macau Pataca",
            "MRU - Mauritanian Ouguiya",
            "MUR - Mauritian Rupee",
            "MVR - Maldivian Rufiyaa",
            "MWK - Malawian Kwacha",
            "MXN - Mexican Peso",
            "MYR - Malaysian Ringgit",
            "MZN - Mozambican Metical",

            "NAD - Namibian Dollar",
            "NGN - Nigerian Naira",
            "NIO - Nicaraguan Cordoba",
            "NOK - Norwegian Krone",
            "NPR - Nepalese Rupee",
            "NZD - New Zealand Dollar",

            "OMR - Omani Rial",

            "PAB - Panamanian Balboa",
            "PEN - Peruvian Sol",
            "PGK - Papua New Guinean Kina",
            "PHP - Philippine Peso",
            "PKR - Pakistani Rupee",
            "PLN - Polish Zloty",
            "PYG - Paraguayan Guarani",

            "QAR - Qatari Riyal",

            "RON - Romanian Leu",
            "RSD - Serbian Dinar",
            "RUB - Russian Ruble",
            "RWF - Rwandan Franc",

            "SAR - Saudi Riyal",
            "SBD - Solomon Islands Dollar",
            "SCR - Seychellois Rupee",
            "SDG - Sudanese Pound",
            "SEK - Swedish Krona",
            "SGD - Singapore Dollar",
            "SHP - Saint Helena Pound",
            "SLE - Sierra Leonean Leone",
            "SOS - Somali Shilling",
            "SRD - Surinamese Dollar",
            "SSP - South Sudanese Pound",
            "STN - Sao Tome Dobra",
            "SYP - Syrian Pound",

            "SZL - Eswatini Lilangeni",

            "THB - Thai Baht",
            "TJS - Tajikistani Somoni",
            "TMT - Turkmenistani Manat",
            "TND - Tunisian Dinar",
            "TOP - Tongan Paʻanga",
            "TRY - Turkish Lira",
            "TTD - Trinidad Dollar",
            "TWD - Taiwan Dollar",
            "TZS - Tanzanian Shilling",

            "UAH - Ukrainian Hryvnia",
            "UGX - Ugandan Shilling",
            "USD - US Dollar",
            "UYU - Uruguayan Peso",
            "UZS - Uzbekistani Som",

            "VES - Venezuelan Bolívar",
            "VND - Vietnamese Dong",
            "VUV - Vanuatu Vatu",

            "WST - Samoan Tala",

            "XAF - Central African CFA Franc",
            "XCD - East Caribbean Dollar",
            "XOF - West African CFA Franc",
            "XPF - CFP Franc",

            "YER - Yemeni Rial",

            "ZAR - South African Rand",
            "ZMW - Zambian Kwacha",
            "ZWL - Zimbabwean Dollar"
    };
    @Override
    protected void onCreate(Bundle savedInstanceState) {

        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_currency);

        // INITIALIZE VIEWS

        inputAmount =
                findViewById(R.id.inputAmount);

        autoFrom =
                findViewById(R.id.autoFrom);

        autoTo =
                findViewById(R.id.autoTo);

        btnConvertCurrency =
                findViewById(R.id.btnConvertCurrency);

        txtCurrencyResult =
                findViewById(R.id.txtCurrencyResult);

        // ADAPTER

        ArrayAdapter<String> adapter =
                new ArrayAdapter<>(
                        this,
                        android.R.layout.simple_dropdown_item_1line,
                        currencies
                );

        autoFrom.setAdapter(adapter);

        autoTo.setAdapter(adapter);

        // SHOW DROPDOWN

        autoFrom.setOnClickListener(v ->
                autoFrom.showDropDown());

        autoTo.setOnClickListener(v ->
                autoTo.showDropDown());

        // DEFAULT VALUES

        autoFrom.setText(
                "INR - Indian Rupee",
                false
        );

        autoTo.setText(
                "USD - US Dollar",
                false
        );

        // BUTTON ANIMATION

        btnConvertCurrency.setAlpha(0f);

        btnConvertCurrency.animate()
                .alpha(1f)
                .setDuration(1200);

        // BUTTON CLICK

        btnConvertCurrency.setOnClickListener(v -> {


            convertCurrency();

        });
    }

    private void convertCurrency() {

        String amountText =
                inputAmount.getText()
                        .toString()
                        .trim();

        if (amountText.isEmpty()) {

            Toast.makeText(
                    this,
                    "Enter Amount",
                    Toast.LENGTH_SHORT
            ).show();

            return;
        }

        double amount =
                Double.parseDouble(amountText);

        // GET FULL TEXT

        String fromText =
                autoFrom.getText()
                        .toString();

        String toText =
                autoTo.getText()
                        .toString();

        // EXTRACT CODE

        String from =
                fromText.substring(0, 3);

        String to =
                toText.substring(0, 3);

        // API URL

        String url =
                "https://open.er-api.com/v6/latest/" + from;

        RequestQueue queue =
                Volley.newRequestQueue(this);

        JsonObjectRequest request =
                new JsonObjectRequest(
                        Request.Method.GET,
                        url,
                        null,

                        response -> {

                            try {

                                JSONObject rates =
                                        response.getJSONObject("rates");

                                double rate =
                                        rates.getDouble(to);

                                double convertedAmount =
                                        amount * rate;

                                txtCurrencyResult.setText(
                                        String.format(
                                                "%.2f %s = %.2f %s",
                                                amount,
                                                from,
                                                convertedAmount,
                                                to
                                        )
                                );

                                // RESULT ANIMATION

                                txtCurrencyResult.setAlpha(0f);

                                txtCurrencyResult.animate()
                                        .alpha(1f)
                                        .setDuration(1000);

                            } catch (Exception e) {

                                txtCurrencyResult.setText(
                                        "Conversion Failed"
                                );

                                e.printStackTrace();
                            }

                        },

                        error -> {

                            txtCurrencyResult.setText(
                                    "Network Error"
                            );

                            error.printStackTrace();
                        }
                );

        queue.add(request);
    }
}
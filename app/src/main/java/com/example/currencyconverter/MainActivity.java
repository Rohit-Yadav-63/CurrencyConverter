package com.example.currencyconverter;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;
import android.content.Intent;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    EditText amount;
    Spinner fromcurrency;
    Spinner tocurrency;
    TextView result;
    Button convertbtn;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);



        String[] currency = {"INR","USD","EUR","JPY"};

        amount = findViewById(R.id.amount);
        fromcurrency = findViewById(R.id.currency);
        tocurrency = findViewById(R.id.tocurrency);
        result = findViewById(R.id.result);
        convertbtn = findViewById(R.id.convertbtn);

        // Adapter to show list in spinner

        ArrayAdapter<String> adapter = new ArrayAdapter<>(this,android.R.layout.simple_spinner_dropdown_item,
                currency);

        // set adapter to both drop down
        fromcurrency.setAdapter(adapter);
        tocurrency.setAdapter(adapter);

        convertbtn.setOnClickListener(v -> convertC()); // function call


        Button settingbtn = findViewById(R.id.settingsbtn);

        settingbtn.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, MainActivity2.class);
            startActivity(intent);
        });

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

    }

    public void convertC() {

        String amountstr = amount.getText().toString(); // get input
        if (amountstr.isEmpty()) {
            result.setText("Please Enter Amount");
            return;

        }


        double amt = Double.parseDouble(amountstr); // this fxn convert string amount to decimal amount

        String from = fromcurrency.getSelectedItem().toString();
        String to = tocurrency.getSelectedItem().toString();

        double rate = getRate(from, to); // Function call

        double converte = amt * rate;

        // Show result
        result.setText("Converted: " + converte);
    }

    public double getRate(String from, String to){
        if(from.equals(to))
            return 1;
        if (from.equals("INR") && to.equals("USD")) return 0.012;
        if (from.equals("INR") && to.equals("EUR")) return 0.011;
        if (from.equals("INR") && to.equals("JPY")) return 1.8;

        if (from.equals("USD") && to.equals("INR")) return 94;
        if (from.equals("USD") && to.equals("EUR")) return 0.92;
        if (from.equals("USD") && to.equals("JPY")) return 150;

        if (from.equals("EUR") && to.equals("INR")) return 90;
        if (from.equals("EUR") && to.equals("USD")) return 1.1;
        if (from.equals("EUR") && to.equals("JPY")) return 160;

        if (from.equals("JPY") && to.equals("INR")) return 0.55;
        if (from.equals("JPY") && to.equals("USD")) return 0.0067;
        if (from.equals("JPY") && to.equals("EUR")) return 0.006;

        return 1;
    }


}
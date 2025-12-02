package com.example.individualassignment;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    EditText downPayment, loanPeriod, interestRate, vehiclePrice;
    Button calculateBtn;
    TextView Result;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        //toolbar
        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);


        // Connect UI elements to variables
        downPayment = findViewById(R.id.downPayment);
        loanPeriod = findViewById(R.id.loanPeriod);
        interestRate = findViewById(R.id.interestRate);
        vehiclePrice = findViewById(R.id.vehiclePrice);
        calculateBtn = findViewById(R.id.calculateBtn);
        Result = findViewById(R.id.Result);
// Button click event
        calculateBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
// Get numbers from input
                double dp = Double.parseDouble(downPayment.getText().toString());
                int lp = Integer.parseInt(loanPeriod.getText().toString());
                double ir = Double.parseDouble(interestRate.getText().toString());
                double vp = Double.parseDouble(vehiclePrice.getText().toString());
// Calculation
                // Step 1: Loan Amount
                double loanAmount = vp - dp;

                // Step 2: Total Interest
                double totalInterest = loanAmount * (ir / 100) * lp;

                // Step 3: Total Payment
                double totalPayment = loanAmount + totalInterest;

                // Step 4: Monthly Payment
                double monthlyPayment = totalPayment / (lp * 12);
// Display the result
                String output = "Loan Amount: RM " + String.format("%.2f", loanAmount)
                        + "\nTotal Interest: RM " + String.format("%.2f", totalInterest)
                        + "\nTotal Payment: RM " + String.format("%.2f", totalPayment)
                        + "\nMonthly Payment: RM " + String.format("%.2f", monthlyPayment);

                Result.setText("Result: " + output);
            }
        });


        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }

    //navigation bar Menu
    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.main_menu, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        int id = item.getItemId();
        if (id == R.id.home) {
            // Go to Home Page
            Intent intent = new Intent(MainActivity.this, MainActivity.class);
            startActivity(intent);
            return true;
        } else if (id == R.id.about) {
            // Go to About Page
            Intent intent = new Intent(MainActivity.this, AboutActivity.class);
            startActivity(intent);
            return true;
        }
        return super.onOptionsItemSelected(item);
    }
}

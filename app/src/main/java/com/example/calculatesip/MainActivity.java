package com.example.calculatesip;

import android.os.Bundle;
import android.view.View;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    private EditText etAmount, etRate, etYears;
    private RadioGroup rgFreq;
    private Button btnCalculate;
    private TextView tvResult;
    private PieChartView pieChart;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setTheme(R.style.Theme_CalculateSip);
        setContentView(R.layout.activity_main);

        // 1. Bind UI
        etAmount     = findViewById(R.id.etAmount);
        etRate       = findViewById(R.id.etRate);
        etYears      = findViewById(R.id.etYears);
        rgFreq       = findViewById(R.id.rgFrequency);
        btnCalculate = findViewById(R.id.btnCalculate);
        tvResult     = findViewById(R.id.tvResult);
        pieChart     = findViewById(R.id.pieChart);

        // 2. Set listener
        btnCalculate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calculateAndShow();
            }
        });
    }

    private void calculateAndShow() {
        String a = etAmount.getText().toString().trim();
        String r = etRate.getText().toString().trim();
        String y = etYears.getText().toString().trim();
        if (a.isEmpty() || r.isEmpty() || y.isEmpty()) {
            tvResult.setText("Please fill all fields");
            return;
        }

        double amount = Double.parseDouble(a);
        double rate   = Double.parseDouble(r);
        int years     = Integer.parseInt(y);

        // 3. Frequency logic
        int freq = 12;
        int sel  = rgFreq.getCheckedRadioButtonId();
        if (sel == R.id.rbQuarterly) freq = 4;
        else if (sel == R.id.rbYearly)   freq = 1;

        // 4. Calculate SIP
        double fv       = SipCalculator.calculate(amount, rate, years, freq);
        double invested = amount * years * freq;
        double gain     = fv - invested;

        // 5. Show text result
        String res = String.format(
                "Total Invested: ₹%.2f\n" +
                        "Interest Gain: ₹%.2f\n" +
                        "Future Value: ₹%.2f",
                invested, gain, fv
        );
        tvResult.setText(res);

        // 6. Update pie chart
        pieChart.setData((float) invested, (float) gain, (float) fv);
    }
}
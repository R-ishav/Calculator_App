package com.example.mycalculator; // Make sure this matches your project package name

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    EditText num1, num2;
    TextView resultView;
    String currentOp = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main); // This links the Java to your XML

        num1 = findViewById(R.id.num1);
        num2 = findViewById(R.id.num2);
        resultView = findViewById(R.id.result_view);

        // Operation selection logic
        findViewById(R.id.btn_add).setOnClickListener(v -> currentOp = "+");
        findViewById(R.id.btn_sub).setOnClickListener(v -> currentOp = "-");
        findViewById(R.id.btn_mul).setOnClickListener(v -> currentOp = "*");
        findViewById(R.id.btn_div).setOnClickListener(v -> currentOp = "/");

        // Equals logic
        findViewById(R.id.btn_equal).setOnClickListener(v -> {
            String s1 = num1.getText().toString();
            String s2 = num2.getText().toString();

            if (s1.isEmpty() || s2.isEmpty() || currentOp.isEmpty()) {
                resultView.setText("Error");
                return;
            }

            double val1 = Double.parseDouble(s1);
            double val2 = Double.parseDouble(s2);
            double res = 0;

            switch (currentOp) {
                case "+": res = val1 + val2; break;
                case "-": res = val1 - val2; break;
                case "*": res = val1 * val2; break;
                case "/": res = (val2 != 0) ? val1 / val2 : 0; break;
            }
            resultView.setText(String.valueOf(res));
        });
    }
}
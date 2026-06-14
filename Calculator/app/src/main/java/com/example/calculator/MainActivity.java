package com.example.calculator;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    TextView tvResult;
    String input = "";
    String operator = "";
    double firstNumber = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        tvResult = findViewById(R.id.tvResult);

        // Number buttons
        int[] numberIds = {
                R.id.btn0, R.id.btn1, R.id.btn2, R.id.btn3,
                R.id.btn4, R.id.btn5, R.id.btn6,
                R.id.btn7, R.id.btn8, R.id.btn9, R.id.btnDot
        };

        for (int id : numberIds) {
            Button b = findViewById(id);
            b.setOnClickListener(v -> {
                input += b.getText().toString();
                tvResult.setText(input);
            });
        }

        // Operators
        findViewById(R.id.btnAdd).setOnClickListener(v -> setOperator("+"));
        findViewById(R.id.btnSub).setOnClickListener(v -> setOperator("-"));
        findViewById(R.id.btnMul).setOnClickListener(v -> setOperator("*"));
        findViewById(R.id.btnDiv).setOnClickListener(v -> setOperator("/"));

        // Equal
        findViewById(R.id.btnEqual).setOnClickListener(v -> calculate());

        // Clear
        findViewById(R.id.btnClear).setOnClickListener(v -> {
            input = "";
            operator = "";
            firstNumber = 0;
            tvResult.setText("0");
        });

        // Scientific
        findViewById(R.id.btnSin).setOnClickListener(v -> applyFunc("sin"));
        findViewById(R.id.btnCos).setOnClickListener(v -> applyFunc("cos"));
        findViewById(R.id.btnLog).setOnClickListener(v -> applyFunc("log"));
    }

    private void setOperator(String op) {
        firstNumber = Double.parseDouble(input);
        operator = op;
        input = "";
    }

    private void calculate() {
        double secondNumber = Double.parseDouble(input);
        double result = 0;

        switch (operator) {
            case "+": result = firstNumber + secondNumber; break;
            case "-": result = firstNumber - secondNumber; break;
            case "*": result = firstNumber * secondNumber; break;
            case "/":
                if (secondNumber == 0) {
                    tvResult.setText("Error");
                    return;
                }
                result = firstNumber / secondNumber;
                break;
        }

        tvResult.setText(String.valueOf(result));
        input = String.valueOf(result);
    }

    private void applyFunc(String func) {
        if (input.isEmpty()) return;

        double x = Double.parseDouble(input);
        double result = 0;

        switch (func) {
            case "sin":
                result = Math.sin(Math.toRadians(x));
                break;
            case "cos":
                result = Math.cos(Math.toRadians(x));
                break;
            case "log":
                result = Math.log10(x);
                break;
        }

        tvResult.setText(String.valueOf(result));
        input = String.valueOf(result);
    }
}
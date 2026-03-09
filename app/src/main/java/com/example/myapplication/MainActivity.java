package com.example.myapplication;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

public class MainActivity extends AppCompatActivity {

    private EditText inputFirstNumber;
    private EditText inputSecondNumber;
    private TextView textResult;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        inputFirstNumber  = findViewById(R.id.inputFirstNumber);
        inputSecondNumber = findViewById(R.id.inputSecondNumber);
        textResult        = findViewById(R.id.textResult);

        Button buttonPlus     = findViewById(R.id.buttonPlus);
        Button buttonMinus    = findViewById(R.id.buttonMinus);
        Button buttonMultiply = findViewById(R.id.buttonMultiply);
        Button buttonDivide   = findViewById(R.id.buttonDivide);

        buttonPlus.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) { calculate("+"); }
        });
        buttonMinus.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) { calculate("-"); }
        });
        buttonMultiply.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) { calculate("*"); }
        });

        buttonDivide.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) { calculate("/"); }
        });
    }
    private void calculate(String operator){
        String firstStr = inputFirstNumber.getText().toString();
        String secondStr = inputSecondNumber.getText().toString();

        if (firstStr.isEmpty() || secondStr.isEmpty()) {
            textResult.setText("Result: Please enter both numbers");
            return;
        }
        double first  = Double.parseDouble(firstStr);
        double second = Double.parseDouble(secondStr);
        double result;

        switch (operator) {
            case "+":
                result = first + second;
                break;
            case "-":
                result = first - second;
                break;
            case "*":
                result = first * second;
                break;
            case "/":
                if (second == 0) {
                    textResult.setText("Result: Cannot divide by zero");
                    return;
                }
                result = first / second;
                break;
            default:
                return;
        }

        // Show without decimal if result is a whole number
        if (result == (long) result) {
            textResult.setText("Result: " + (long) result);
        } else {
            textResult.setText("Result: " + result);
        }
    }
}
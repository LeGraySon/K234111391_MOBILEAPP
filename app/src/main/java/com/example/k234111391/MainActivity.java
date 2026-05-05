package com.example.k234111391;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.button.MaterialButton;

import java.util.Locale;

public class MainActivity extends AppCompatActivity {

    private TextView tvDisplay;
    private String currentInput = "";
    private String lastOperator = "";
    private double firstValue = Double.NaN;
    private boolean isOperatorClicked = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        
        tvDisplay = findViewById(R.id.tv_display);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        setupButtons();
    }

    private void setupButtons() {
        View gridLayout = findViewById(R.id.gl_buttons);
        if (gridLayout instanceof android.widget.GridLayout) {
            android.widget.GridLayout gl = (android.widget.GridLayout) gridLayout;
            for (int i = 0; i < gl.getChildCount(); i++) {
                View v = gl.getChildAt(i);
                if (v instanceof MaterialButton) {
                    v.setOnClickListener(this::onButtonClick);
                }
            }
        }
    }

    private void onButtonClick(View view) {
        MaterialButton button = (MaterialButton) view;
        String text = button.getText().toString();

        switch (text) {
            case "C":
                currentInput = "";
                firstValue = Double.NaN;
                lastOperator = "";
                tvDisplay.setText("0");
                break;
            case "⌫":
                if (!currentInput.isEmpty()) {
                    currentInput = currentInput.substring(0, currentInput.length() - 1);
                    tvDisplay.setText(currentInput.isEmpty() ? "0" : currentInput);
                }
                break;
            case "=":
                calculateResult();
                lastOperator = "";
                break;
            case "+":
            case "-":
            case "×":
            case "÷":
            case "mod":
            case "xʸ":
                handleOperator(text);
                break;
            case "√x":
                if (!currentInput.isEmpty()) {
                    double val = Double.parseDouble(currentInput);
                    tvDisplay.setText(formatResult(Math.sqrt(val)));
                    currentInput = tvDisplay.getText().toString();
                }
                break;
            case "x²":
                if (!currentInput.isEmpty()) {
                    double val = Double.parseDouble(currentInput);
                    tvDisplay.setText(formatResult(val * val));
                    currentInput = tvDisplay.getText().toString();
                }
                break;
            case "log":
                if (!currentInput.isEmpty()) {
                    double val = Double.parseDouble(currentInput);
                    tvDisplay.setText(formatResult(Math.log10(val)));
                    currentInput = tvDisplay.getText().toString();
                }
                break;
            case "ln":
                if (!currentInput.isEmpty()) {
                    double val = Double.parseDouble(currentInput);
                    tvDisplay.setText(formatResult(Math.log(val)));
                    currentInput = tvDisplay.getText().toString();
                }
                break;
            case "1/x":
                if (!currentInput.isEmpty()) {
                    double val = Double.parseDouble(currentInput);
                    tvDisplay.setText(formatResult(1.0 / val));
                    currentInput = tvDisplay.getText().toString();
                }
                break;
            case "|x|":
                if (!currentInput.isEmpty()) {
                    double val = Double.parseDouble(currentInput);
                    tvDisplay.setText(formatResult(Math.abs(val)));
                    currentInput = tvDisplay.getText().toString();
                }
                break;
            case "10ˣ":
                if (!currentInput.isEmpty()) {
                    double val = Double.parseDouble(currentInput);
                    tvDisplay.setText(formatResult(Math.pow(10, val)));
                    currentInput = tvDisplay.getText().toString();
                }
                break;
            case "exp":
                if (!currentInput.isEmpty()) {
                    double val = Double.parseDouble(currentInput);
                    tvDisplay.setText(formatResult(Math.exp(val)));
                    currentInput = tvDisplay.getText().toString();
                }
                break;
            case "n!":
                if (!currentInput.isEmpty()) {
                    double val = Double.parseDouble(currentInput);
                    tvDisplay.setText(formatResult(factorial(val)));
                    currentInput = tvDisplay.getText().toString();
                }
                break;
            case "+/-":
                if (!currentInput.isEmpty()) {
                    if (currentInput.startsWith("-")) {
                        currentInput = currentInput.substring(1);
                    } else {
                        currentInput = "-" + currentInput;
                    }
                    tvDisplay.setText(currentInput);
                }
                break;
            case "π":
                currentInput = String.valueOf(Math.PI);
                tvDisplay.setText(currentInput);
                break;
            case "e":
                currentInput = String.valueOf(Math.E);
                tvDisplay.setText(currentInput);
                break;
            default:
                if (isOperatorClicked) {
                    currentInput = "";
                    isOperatorClicked = false;
                }
                currentInput += text;
                tvDisplay.setText(currentInput);
                break;
        }
    }

    private void handleOperator(String operator) {
        if (!currentInput.isEmpty()) {
            firstValue = Double.parseDouble(currentInput);
            lastOperator = operator;
            isOperatorClicked = true;
        }
    }

    private void calculateResult() {
        if (!Double.isNaN(firstValue) && !currentInput.isEmpty()) {
            double secondValue = Double.parseDouble(currentInput);
            double result = 0;
            switch (lastOperator) {
                case "+": result = firstValue + secondValue; break;
                case "-": result = firstValue - secondValue; break;
                case "×": result = firstValue * secondValue; break;
                case "÷": 
                    if (secondValue != 0) result = firstValue / secondValue;
                    else {
                        tvDisplay.setText("Error");
                        return;
                    }
                    break;
                case "mod": result = firstValue % secondValue; break;
                case "xʸ": result = Math.pow(firstValue, secondValue); break;
            }
            tvDisplay.setText(formatResult(result));
            currentInput = tvDisplay.getText().toString();
            firstValue = Double.NaN;
        }
    }

    private double factorial(double n) {
        if (n < 0) return Double.NaN;
        double result = 1;
        for (int i = 1; i <= (int)n; i++) {
            result *= i;
        }
        return result;
    }

    private String formatResult(double d) {
        if (d == (long) d)
            return String.format(Locale.getDefault(), "%d", (long) d);
        else
            return String.format(Locale.getDefault(), "%s", d);
    }
}
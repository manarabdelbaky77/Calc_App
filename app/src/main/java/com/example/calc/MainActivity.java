package com.example.calc;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    TextView tvResult, tvhistory;

    double firstNumber = 0;
    double secondNumber = 0;
    double result = 0;
    String operator = "";
    String expression = "";
    boolean operatorPressed = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        tvResult = findViewById(R.id.tvDisplay);
        tvResult.setText("0");
        tvhistory = findViewById(R.id.tvHistory);
    }

    public void onButtonClick(View v) {
        String tag = v.getTag().toString();

        if (!tag.equals("=") && !tag.equals("C") && !tag.equals("DE")) {
            expression += tag;
            tvhistory.setText(expression);
        }

        switch (tag) {
            case "0": case "1": case "2": case "3": case "4":
            case "5": case "6": case "7": case "8": case "9":
            case ".":
                handleNumber(tag);
                break;

            case "+": case "-": case "*": case "/":
                handleOperator(tag);
                break;

            case "%":
                handlePercent();
                break;

            case "=":
                handleEqual();
                break;

            case "sqrt":
                calculateSqrt();
                break;

            case "square":
                calculateSquare();
                break;

            case "fraction":
                calculateFraction();
                break;

            case "DE":
                handleDelete();
                break;

            case "C":
                handleClear();
                break;
        }
    }

    private void handleNumber(String tag) {
        if (tag.equals(".")) {
            if (tvResult.getText().toString().contains(".")) {
                return;
            }
        }

        if (tvResult.getText().toString().equals("0") && !tag.equals(".")) {
            tvResult.setText(tag); // replace leading zero
        } else {
            tvResult.setText(tvResult.getText().toString() + tag); // append
        }

        if (!operatorPressed) {
            firstNumber = Double.parseDouble(tvResult.getText().toString());
        } else {
            secondNumber = Double.parseDouble(tvResult.getText().toString());
        }
    }

    private void handleOperator(String op) {
        if (operatorPressed) {
            if (secondNumber != 0) {
                result = calculate(firstNumber, secondNumber, operator);
                operator = op;
                firstNumber = result;
                tvResult.setText("");
                secondNumber = 0;
            }
        } else {
            firstNumber = Double.parseDouble(tvResult.getText().toString());
            operator = op;
            operatorPressed = true;
            tvResult.setText("");
        }
    }

    private void handlePercent() {
        if (!operatorPressed) {
            firstNumber = firstNumber / 100;
            tvResult.setText(String.valueOf(firstNumber));
        } else {
            secondNumber = secondNumber / 100;
            tvResult.setText(String.valueOf(secondNumber));
        }
    }

    private void handleEqual() {
        result = calculate(firstNumber, secondNumber, operator);
        tvResult.setText(String.valueOf(result));
        firstNumber = result;
        secondNumber = 0;
        operator = "";
        operatorPressed = false;
    }

    /*private void calculateSqrt() {
        if (!tvResult.getText().toString().isEmpty()) {
            double num = Double.parseDouble(tvResult.getText().toString());
            if (num < 0) {
                tvResult.setText("Error");
            } else {
                result = Math.sqrt(num);
                tvResult.setText(String.valueOf(result));
                firstNumber = result;
            }
        }
    }*/
    private void calculateSqrt() {
        String t = tvResult.getText().toString();
        if (t.isEmpty() || t.equals("-")) return;

        double num = Double.parseDouble(t);

        if (operatorPressed && "-".equals(operator) && firstNumber == 0) {
            num = -num;
        }

        if (num < 0) {
            tvResult.setText("Error");
            return;
        }

        result = Math.sqrt(num);
        tvResult.setText(String.valueOf(result));
        firstNumber = result;
        secondNumber = 0;
        operator = "";
        operatorPressed = false;
    }

    

    private void calculateSquare() {
        if (!tvResult.getText().toString().isEmpty()) {
            result = Math.pow(Double.parseDouble(tvResult.getText().toString()), 2.0);
            tvResult.setText(String.valueOf(result));
            firstNumber = result;
        }
    }

    private void calculateFraction() {
        if (!tvResult.getText().toString().isEmpty()) {
            double num = Double.parseDouble(tvResult.getText().toString());
            if (num == 0) {
                tvResult.setText("Error");
            } else {
                result = 1 / num;
                tvResult.setText(String.valueOf(result));
                firstNumber = result;
            }
        }
    }

    private void handleDelete() {
        int len = tvResult.getText().length();
        if (len > 1) {
            tvResult.setText(tvResult.getText().subSequence(0, len - 1));
        } else {
            tvResult.setText("0");
            tvhistory.setText("");
            expression = "";
        }
    }

    private void handleClear() {
        firstNumber = 0;
        secondNumber = 0;
        result = 0;
        operator = "";
        operatorPressed = false;
        expression = "";
        tvResult.setText("0");
        tvhistory.setText("");
    }

    private double calculate(double firstNumber, double secondNumber, String operator) {
        switch (operator) {
            case "+": return firstNumber + secondNumber;
            case "-": return firstNumber - secondNumber;
            case "*": return firstNumber * secondNumber;
            case "/":
                if (secondNumber == 0) {
                    tvResult.setText("Error");
                    return 0;
                }
                return firstNumber / secondNumber;
            default:
                return firstNumber;
        }
    }
}

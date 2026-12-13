package com.yoru.p02linearlayout;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_main);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        TextView input = findViewById(R.id.input);

        Button n0 = findViewById(R.id.n0);
        Button n1 = findViewById(R.id.n1);
        Button n2 = findViewById(R.id.n2);
        Button n3 = findViewById(R.id.n3);
        Button n4 = findViewById(R.id.n4);
        Button n5 = findViewById(R.id.n5);
        Button n6 = findViewById(R.id.n6);
        Button n7 = findViewById(R.id.n7);
        Button n8 = findViewById(R.id.n8);
        Button n9 = findViewById(R.id.n9);

        Button addButton = findViewById(R.id.addButton);
        Button subtractButton = findViewById(R.id.subtractButton);
        Button multiplyButton = findViewById(R.id.multiplyButton);
        Button divideButton = findViewById(R.id.divideButton);
        Button resultButton = findViewById(R.id.resultButton);
        Button clearButton = findViewById(R.id.clearButton);

        n0.setOnClickListener(view -> input.append("0"));
        n1.setOnClickListener(view -> input.append("1"));
        n2.setOnClickListener(view -> input.append("2"));
        n3.setOnClickListener(view -> input.append("3"));
        n4.setOnClickListener(view -> input.append("4"));
        n5.setOnClickListener(view -> input.append("5"));
        n6.setOnClickListener(view -> input.append("6"));
        n7.setOnClickListener(view -> input.append("7"));
        n8.setOnClickListener(view -> input.append("8"));
        n9.setOnClickListener(view -> input.append("9"));

        addButton.setOnClickListener(view -> input.append("+"));
        subtractButton.setOnClickListener(view -> input.append("-"));
        multiplyButton.setOnClickListener(view -> input.append("*"));
        divideButton.setOnClickListener(view -> input.append("/"));

        clearButton.setOnClickListener(view -> input.setText(""));

        resultButton.setOnClickListener(view -> {
            String expression = input.getText().toString() + "=";

            String number = "";
            String operator = "";
            double answer = 0;
            boolean firstNumber = true;
            boolean finished = false;

            for (int i = 0; i < expression.length(); i++) {
                char character = expression.charAt(i);

                if (i == 0 && (character == '+' || character == '-')) {
                    number = number + character;
                } else if ((character >= '0' && character <= '9') || character == '.') {
                    number = number + character;
                } else if (character == '+' || character == '-' ||
                        character == '*' || character == '/' || character == '=') {

                    if (number.isEmpty() || number.equals("+") || number.equals("-")) {
                        input.setText("Error");
                        return;
                    }

                    double currentNumber = Double.parseDouble(number);

                    if (firstNumber) {
                        answer = currentNumber;
                        firstNumber = false;
                    } else {
                        if (operator.equals("+")) {
                            answer = answer + currentNumber;
                        } else if (operator.equals("-")) {
                            answer = answer - currentNumber;
                        } else if (operator.equals("*")) {
                            answer = answer * currentNumber;
                        } else if (operator.equals("/")) {
                            if (currentNumber == 0) {
                                input.setText("Cannot divide by zero");
                                return;
                            }
                            answer = answer / currentNumber;
                        }
                    }

                    if (character == '=') {
                        if (firstNumber) {
                            input.setText("Error");
                        } else {
                            input.setText(Double.toString(answer));
                        }
                        finished = true;
                        break;
                    }

                    operator = Character.toString(character);
                    number = "";
                } else {
                    input.setText("Error");
                    return;
                }
            }

            if (!finished) {
                input.setText("Error");
            }
        });


    }
}
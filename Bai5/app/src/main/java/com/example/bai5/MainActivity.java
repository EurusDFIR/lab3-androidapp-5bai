package com.example.bai5;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    private EditText edtInput;
    private String operator = "";
    private boolean hasOperator = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        edtInput = findViewById(R.id.edtInput);
        Button btnDelete = findViewById(R.id.btnDelete);
        Button btn0 = findViewById(R.id.btn0);
        Button btn1 = findViewById(R.id.btn1);
        Button btn2 = findViewById(R.id.btn2);
        Button btn3 = findViewById(R.id.btn3);
        Button btn4 = findViewById(R.id.btn4);
        Button btn5 = findViewById(R.id.btn5);
        Button btn6 = findViewById(R.id.btn6);
        Button btn7 = findViewById(R.id.btn7);
        Button btn8 = findViewById(R.id.btn8);
        Button btn9 = findViewById(R.id.btn9);
        Button btnAdd = findViewById(R.id.btnAdd);
        Button btnSub = findViewById(R.id.btnSub);
        Button btnMul = findViewById(R.id.btnMul);
        Button btnDiv = findViewById(R.id.btnDiv);
        Button btnDot = findViewById(R.id.btnDot);
        Button btnEqual = findViewById(R.id.btnEqual);

        View.OnClickListener numberListener = v -> {
            Button b = (Button) v;
            edtInput.append(b.getText());
        };
        btn0.setOnClickListener(numberListener);
        btn1.setOnClickListener(numberListener);
        btn2.setOnClickListener(numberListener);
        btn3.setOnClickListener(numberListener);
        btn4.setOnClickListener(numberListener);
        btn5.setOnClickListener(numberListener);
        btn6.setOnClickListener(numberListener);
        btn7.setOnClickListener(numberListener);
        btn8.setOnClickListener(numberListener);
        btn9.setOnClickListener(numberListener);
        btnDot.setOnClickListener(numberListener);

        View.OnClickListener operatorListener = v -> {
            if (!hasOperator && edtInput.getText().length() > 0) {
                Button b = (Button) v;
                edtInput.append(b.getText());
                operator = b.getText().toString();
                hasOperator = true;
            }
        };
        btnAdd.setOnClickListener(operatorListener);
        btnSub.setOnClickListener(operatorListener);
        btnMul.setOnClickListener(operatorListener);
        btnDiv.setOnClickListener(operatorListener);

        btnDelete.setOnClickListener(v -> {
            edtInput.setText("");
            hasOperator = false;
            operator = "";
        });

        btnEqual.setOnClickListener(v -> {
            String input = edtInput.getText().toString();
            if (!hasOperator || operator.isEmpty()) return;
            String[] parts = input.split("[+\\-×÷]");
            if (parts.length < 2) return;
            try {
                double num1 = Double.parseDouble(parts[0]);
                double num2 = Double.parseDouble(parts[1]);
                double result = 0;
                switch (operator) {
                    case "+": result = num1 + num2; break;
                    case "-": result = num1 - num2; break;
                    case "×": result = num1 * num2; break;
                    case "÷": result = num2 != 0 ? num1 / num2 : 0; break;
                }
                if (operator.equals("÷") && num2 == 0) {
                    edtInput.setText("Error");
                } else {
                    if (result == (long) result)
                        edtInput.setText(String.valueOf((long) result));
                    else
                        edtInput.setText(String.valueOf(result));
                }
            } catch (Exception e) {
                edtInput.setText("Error");
            }
            hasOperator = false;
            operator = "";
        });
    }
}
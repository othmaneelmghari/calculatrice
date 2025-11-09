package com.example.calculator;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

public class ScientificFragment extends Fragment {

    private TextView tv;
    private String current = "";
    private String operator = "";
    private double oldValue = 0;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_scientific, container, false);
        tv = view.findViewById(R.id.tvDisplaySci);

        // Digits
        int[] digitIds = {R.id.btn0, R.id.btn1, R.id.btn2, R.id.btn3, R.id.btn4, R.id.btn5, R.id.btn6, R.id.btn7, R.id.btn8, R.id.btn9};
        View.OnClickListener digitListener = v -> {
            current += ((Button) v).getText().toString();
            tv.setText(current);
        };
        for (int id : digitIds) view.findViewById(id).setOnClickListener(digitListener);

        // Operators
        view.findViewById(R.id.btnPlus).setOnClickListener(v -> setOp("+"));
        view.findViewById(R.id.btnMinus).setOnClickListener(v -> setOp("-"));
        view.findViewById(R.id.btnMultiply).setOnClickListener(v -> setOp("*"));
        view.findViewById(R.id.btnDivide).setOnClickListener(v -> setOp("/"));

        // Scientific functions
        view.findViewById(R.id.btnSin).setOnClickListener(v -> scientific("sin"));
        view.findViewById(R.id.btnCos).setOnClickListener(v -> scientific("cos"));
        view.findViewById(R.id.btnTan).setOnClickListener(v -> scientific("tan"));
        view.findViewById(R.id.btnSqrt).setOnClickListener(v -> scientific("sqrt"));
        view.findViewById(R.id.btnSquare).setOnClickListener(v -> scientific("square"));

        // Equal
        view.findViewById(R.id.btnEqual).setOnClickListener(v -> calculate());

        // Clear
        view.findViewById(R.id.btnC).setOnClickListener(v -> {
            current = "";
            operator = "";
            oldValue = 0;
            tv.setText("0");
        });

        return view;
    }

    private void setOp(String op) {
        if (!current.isEmpty()) {
            oldValue = Double.parseDouble(current);
            current = "";
        }
        operator = op;
    }

    private void calculate() {
        if (operator.isEmpty() || current.isEmpty()) return;

        double newValue = Double.parseDouble(current);
        double result = 0;

        switch (operator) {
            case "+": result = oldValue + newValue; break;
            case "-": result = oldValue - newValue; break;
            case "*": result = oldValue * newValue; break;
            case "/":
                if (newValue != 0) result = oldValue / newValue;
                else { tv.setText("Erreur"); return; }
                break;
        }

        current = String.valueOf(result);
        tv.setText(current);
        operator = "";
    }

    private void scientific(String type) {
        if (current.isEmpty()) return;

        double value = Double.parseDouble(current);
        double result = 0;

        switch (type) {
            case "sin": result = Math.sin(Math.toRadians(value)); break;
            case "cos": result = Math.cos(Math.toRadians(value)); break;
            case "tan": result = Math.tan(Math.toRadians(value)); break;
            case "sqrt": result = Math.sqrt(value); break;
            case "square": result = value * value; break;
        }

        current = String.valueOf(result);
        tv.setText(current);
    }
}

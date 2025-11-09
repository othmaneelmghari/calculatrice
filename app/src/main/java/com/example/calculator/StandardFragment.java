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

public class StandardFragment extends Fragment {

    private TextView tvDisplay;
    private String current = "";
    private String operator = "";
    private double oldValue = 0;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_standard, container, false);

        tvDisplay = view.findViewById(R.id.tvDisplay);

        // Digits
        int[] digitIds = {R.id.btn0, R.id.btn1, R.id.btn2, R.id.btn3, R.id.btn4, R.id.btn5, R.id.btn6, R.id.btn7, R.id.btn8, R.id.btn9};
        View.OnClickListener digitListener = v -> {
            Button b = (Button) v;
            current += b.getText().toString();
            tvDisplay.setText(current);
        };
        for (int id : digitIds) view.findViewById(id).setOnClickListener(digitListener);

        // Operators
        view.findViewById(R.id.btnPlus).setOnClickListener(v -> setOperator("+"));
        view.findViewById(R.id.btnMinus).setOnClickListener(v -> setOperator("-"));
        view.findViewById(R.id.btnMultiply).setOnClickListener(v -> setOperator("*"));
        view.findViewById(R.id.btnDivide).setOnClickListener(v -> setOperator("/"));

        // %
        view.findViewById(R.id.btnPercent).setOnClickListener(v -> {
            if (!current.isEmpty()) {
                double value = Double.parseDouble(current) / 100;
                current = String.valueOf(value);
                tvDisplay.setText(current);
            }
        });

        // =
        view.findViewById(R.id.btnEqual).setOnClickListener(v -> calculate());

        // C (Clear)
        view.findViewById(R.id.btnC).setOnClickListener(v -> {
            current = "";
            operator = "";
            oldValue = 0;
            tvDisplay.setText("0");
        });

        return view;
    }

    private void setOperator(String op) {
        if (!current.isEmpty()) {
            oldValue = Double.parseDouble(current);
            current = "";
        }
        operator = op;
    }

    private void calculate() {
        if (current.isEmpty() || operator.isEmpty()) return;

        double newValue = Double.parseDouble(current);
        double result = 0;

        switch (operator) {
            case "+": result = oldValue + newValue; break;
            case "-": result = oldValue - newValue; break;
            case "*": result = oldValue * newValue; break;
            case "/":
                if (newValue != 0) result = oldValue / newValue;
                else {
                    tvDisplay.setText("Erreur");
                    return;
                }
                break;
        }

        current = String.valueOf(result);
        tvDisplay.setText(current);
        operator = "";
    }
}

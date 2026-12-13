package com.example.prg2prog;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    Button b1, b2, b3, b4, b5, b6, b7, b8, b9, b0, bdot, bcl, bplus, bminus, bmulti, bdiv, beql;
    EditText ET_Result;
    float v1, v2;
    boolean add, sub, multi, div;

    @SuppressLint("SetTextI18n")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        b1 = findViewById(R.id.btn_one);
        b2 = findViewById(R.id.btn_two);
        b3 = findViewById(R.id.btn_three);
        b4 = findViewById(R.id.btn_four);
        b5 = findViewById(R.id.btn_five);
        b6 = findViewById(R.id.btn_six);
        b7 = findViewById(R.id.btn_seven);
        b8 = findViewById(R.id.btn_eight);
        b9 = findViewById(R.id.btn_nine);
        b0 = findViewById(R.id.btn_zero);
        bdot = findViewById(R.id.btn_dot);
        bcl = findViewById(R.id.btn_clear);
        bplus = findViewById(R.id.btn_plus);
        bminus = findViewById(R.id.btn_minus);
        bmulti = findViewById(R.id.btn_multi);
        bdiv = findViewById(R.id.btn_divide);
        beql = findViewById(R.id.btn_eql);
        ET_Result = findViewById(R.id.ET_Result);

        View.OnClickListener numberListener = view -> {
            Button b = (Button) view;
            ET_Result.setText(ET_Result.getText().toString() + b.getText().toString());
        };

        b1.setOnClickListener(numberListener);
        b2.setOnClickListener(numberListener);
        b3.setOnClickListener(numberListener);
        b4.setOnClickListener(numberListener);
        b5.setOnClickListener(numberListener);
        b6.setOnClickListener(numberListener);
        b7.setOnClickListener(numberListener);
        b8.setOnClickListener(numberListener);
        b9.setOnClickListener(numberListener);
        b0.setOnClickListener(numberListener);

        bdot.setOnClickListener(view -> {
            String current = ET_Result.getText().toString();
            if (!current.contains(".")) {
                ET_Result.setText(current.isEmpty() ? "0." : current + ".");
            }
        });

        bcl.setOnClickListener(view -> {
            ET_Result.setText("");
            v1 = 0f;
            v2 = 0f;
            add = sub = multi = div = false;
        });

        bplus.setOnClickListener(view -> setOperator(true, false, false, false));
        bminus.setOnClickListener(view -> setOperator(false, true, false, false));
        bmulti.setOnClickListener(view -> setOperator(false, false, true, false));
        bdiv.setOnClickListener(view -> setOperator(false, false, false, true));

        beql.setOnClickListener(view -> {
            String text = ET_Result.getText().toString().trim();
            if (text.isEmpty() || text.equals(".")) return;

            v2 = Float.parseFloat(text);
            if (add) {
                ET_Result.setText(String.valueOf(v1 + v2));
                add = false;
            } else if (sub) {
                ET_Result.setText(String.valueOf(v1 - v2));
                sub = false;
            } else if (multi) {
                ET_Result.setText(String.valueOf(v1 * v2));
                multi = false;
            } else if (div) {
                if (v2 == 0f) {
                    ET_Result.setText("Error");
                } else {
                    ET_Result.setText(String.valueOf(v1 / v2));
                }
                div = false;
            }
        });
    }

    private void setOperator(boolean isAdd, boolean isSub, boolean isMulti, boolean isDiv) {
        String text = ET_Result.getText().toString().trim();
        if (text.isEmpty() || text.equals(".")) return;

        v1 = Float.parseFloat(text);
        add = isAdd;
        sub = isSub;
        multi = isMulti;
        div = isDiv;
        ET_Result.setText("");
    }
}

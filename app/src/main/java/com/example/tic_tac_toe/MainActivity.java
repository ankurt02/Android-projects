package com.example.tic_tac_toe;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import android.widget.Button;
import android.widget.Toast;

public class MainActivity extends AppCompatActivity {

    Button btn1, btn2, btn3, btn4, btn5, btn6, btn7, btn8, btn9;


    int flag =0;

    String b1, b2, b3, b4, b5, b6, b7, b8, b9;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);


        init();
    }

    public void init() {
        btn1 = findViewById(R.id.btn1);
        btn2 = findViewById(R.id.btn2);
        btn3 = findViewById(R.id.btn3);
        btn4 = findViewById(R.id.btn4);
        btn5 = findViewById(R.id.btn5);
        btn6 = findViewById(R.id.btn6);
        btn7 = findViewById(R.id.btn7);
        btn8 = findViewById(R.id.btn8);
        btn9 = findViewById(R.id.btn9);
    }


    public void Check(View v) {
        Button currentBtn = (Button) v; // the View bring the reference also with itself,
        // assigining it to a currentBtn variable,
        // the Button does not accepts objects of View, the the View v is type-casted into Button


        if (currentBtn.getText().toString().equals("")) {

            if (flag % 2 ==0) {
                currentBtn.setText("X");
            } else {
                currentBtn.setText("0");
            }
            flag++;


            if (flag > 4) {
                b1 = btn1.getText().toString();
                b2 = btn2.getText().toString();
                b3 = btn3.getText().toString();
                b4 = btn4.getText().toString();
                b5 = btn5.getText().toString();
                b6 = btn6.getText().toString();
                b7 = btn7.getText().toString();
                b8 = btn8.getText().toString();
                b9 = btn9.getText().toString();


            /// Conditions

            // 1st condition - horizontal - first row
            if (b1.equals(b2) && b2.equals(b3) && !b1.equals("")){
                Toast.makeText(this, "Winner is " + b1, Toast.LENGTH_SHORT).show();
                RestartGame();
            }

            // 2nd condition - horizontal - second row
            else if (b4.equals(b5) && b5.equals(b6) && !b4.equals("")) {
                Toast.makeText(this, "Winner is " + b4, Toast.LENGTH_SHORT).show();
                RestartGame();
            }

            // 3rd condition - horizontal - third row
            else if (b7.equals(b8) && b8.equals(b9) && !b7.equals("")) {
                Toast.makeText(this, "Winner is " + b7, Toast.LENGTH_SHORT).show();
                RestartGame();
            }

            // 4th condition - vertical - first column
            else if (b1.equals(b4) && b4.equals(b7) && !b1.equals("")) {
                Toast.makeText(this, "Winner is " + b1, Toast.LENGTH_SHORT).show();
                RestartGame();
            }
            // 5th condition - vertical - second column
            else if (b2.equals(b5) && b5.equals(b8) && !b2.equals("")) {
                Toast.makeText(this, "Winner is " + b2, Toast.LENGTH_SHORT).show();
                RestartGame();
            }
            // 6th condition - vertical - third column
            else if (b3.equals(b6) && b6.equals(b9) && !b3.equals("")) {
                Toast.makeText(this, "Winner is " + b3, Toast.LENGTH_SHORT).show();
                RestartGame();
            }
            // 7th condition - diagonal - 1-9
            else if (b1.equals(b5) && b5.equals(b9) && !b1.equals("")) {
                Toast.makeText(this, "Winner is " + b1, Toast.LENGTH_SHORT).show();
                RestartGame();
            }
            // 8th condition - diagonal - 3-7
            else if (b3.equals(b5) && b5.equals(b7) && !b1.equals("")) {
                Toast.makeText(this, "Winner is " + b3, Toast.LENGTH_SHORT).show();
                RestartGame();
            } else if (flag==9) {
                Toast.makeText(this, "Game ended in a draw", Toast.LENGTH_SHORT).show();
                RestartGame();
            }
            }
        }
    }

    public void RestartGame() {
        btn1.setText("");
        btn2.setText("");
        btn3.setText("");
        btn4.setText("");
        btn5.setText("");
        btn6.setText("");
        btn7.setText("");
        btn8.setText("");
        btn9.setText("");
        flag = 0;
    }
}
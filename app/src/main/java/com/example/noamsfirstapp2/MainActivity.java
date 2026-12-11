package com.example.noamsfirstapp2;

import android.os.Bundle;
import android.view.View;
import android.view.View.OnClickListener;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.Random;

public class MainActivity extends AppCompatActivity implements OnClickListener{

    int secretNumber;
    int counter;

    EditText etGuess;
    Button btnCheck, btnNewGame;
    TextView tvResult;



    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.btnNewGame), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });



        etGuess = findViewById(R.id.etGuess);
        btnCheck = findViewById(R.id.btnCheck);
        btnNewGame = findViewById(R.id.btnNewGame);
        tvResult = findViewById(R.id.tvResult);

        btnCheck.setOnClickListener(this);
        btnNewGame.setOnClickListener(this);

        startNewGame();
    }


    @Override
    public void onClick(View v) {
        if (v == btnCheck) {
            checkGuess();
        } else if (v == btnNewGame) {
            startNewGame();
        }
    }
    private void startNewGame() {
        secretNumber = new Random().nextInt(100) + 1;
        counter = 0;
        etGuess.setText("");
        tvResult.setText("");
        btnCheck.setEnabled(true);

    }
    private void checkGuess() {
        int guess = Integer.parseInt(etGuess.getText().toString());
        counter++;
        if (guess == secretNumber) {
            tvResult.setText("you won in " + counter + " guesses");
            btnCheck.setEnabled(false);
        } else if (guess < secretNumber) {
            tvResult.setText("too low");
        } else {
            tvResult.setText("too high");
        }
    }

}


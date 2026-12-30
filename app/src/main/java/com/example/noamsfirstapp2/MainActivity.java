package com.example.noamsfirstapp2;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import android.graphics.Color;
public class MainActivity extends AppCompatActivity {

    private static final String TAG = "NoamMainActivity";
    Button btnPlus, btnMinus, btnCheck, btnNewGame, Page1, Page2;
    TextView tvNumber, tvMessage, tvCounter;

    // Game variables
    int counter, randomNumber;
    private View btnMinus10;
    private View btnPlus10;

    private ImageView ivLogo;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.back), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        initViews();

        initListeners();

        newGame();
    }

    private void newGame() {
        counter = 0;
        randomNumber = (int) (Math.random() * 100) + 1; //1-100
        Log.d("GAME", "המספר שהוגרל: " + randomNumber);
        tvNumber.setText(50 + "");
        tvMessage.setTextColor(Color.WHITE);
        ivLogo.setVisibility(View.INVISIBLE);
        tvCounter.setText("מספר ניסיונות: " + counter);
        tvMessage.setText("האם תצליח לנחש?");

        Log.d(TAG, randomNumber + "");

        btnPlus.setEnabled(true);
        btnMinus.setEnabled(true);
        btnCheck.setEnabled(true);
        btnPlus10.setEnabled(true);
        btnMinus10.setEnabled(true);
    }

    private void initViews() {
        btnPlus = findViewById(R.id.btnPlus);
        btnMinus = findViewById(R.id.btnMinus);
        btnCheck = findViewById(R.id.btnCheck);
        btnNewGame = findViewById(R.id.btnNewGame);
        btnMinus10 = findViewById(R.id.btnMinus10);
        btnPlus10 = findViewById(R.id.btnPlus10);

        tvNumber = findViewById(R.id.tvNumber);
        tvMessage = findViewById(R.id.tvMessage);
        tvCounter = findViewById(R.id.tvCounter);

        ivLogo = findViewById(R.id.ivLogo);

        Page1 = findViewById(R.id.Page1);
        Page2 = findViewById(R.id.Page2);
    }

    private void initListeners() {
        btnPlus.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String currentNumber = tvNumber.getText().toString();
                int currentIntNumber = Integer.parseInt(currentNumber);
                // לא לעלות מעל 100
                if (currentIntNumber < 100) {
                    currentIntNumber++;
                    tvNumber.setText(String.format("%d", currentIntNumber));
                }
            }
        });
        btnMinus.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String currentNumber = tvNumber.getText().toString();
                int currentIntNumber = Integer.parseInt(currentNumber);
                // לא לרדת מתחת ל 1
                if (currentIntNumber > 1) {
                    currentIntNumber--;
                    tvNumber.setText(String.format("%d", currentIntNumber));
                }
            }
        });

        btnMinus10.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String currentNumber = tvNumber.getText().toString();
                int currentIntNumber = Integer.parseInt(currentNumber);
                if (currentIntNumber > 10) {
                    currentIntNumber -= 10;
                    tvNumber.setText(String.format("%d", currentIntNumber));
                }
            }
        });

        btnPlus10.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String currentNumber = tvNumber.getText().toString();
                int currentIntNumber = Integer.parseInt(currentNumber);
                if (currentIntNumber < 90) {
                    currentIntNumber += 10;
                    tvNumber.setText(String.format("%d", currentIntNumber));
                }
            }
        });

        btnCheck.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                counter++;
                tvCounter.setText("מספר ניסיונות: " + counter);
                String currentNumber = tvNumber.getText().toString();
                int currentIntNumber = Integer.parseInt(currentNumber);
                if (currentIntNumber < randomNumber && counter <= 10) {
                    if (Math.abs(currentIntNumber-randomNumber) <= 5) {
                        tvMessage.setText("המספר קטן מדי!" + "רותח");
                    }
                    if (currentIntNumber <= (randomNumber + 10)) {
                        tvMessage.setText("המספר קטן מדי!" + "חם");
                    }
                    if (currentIntNumber <= randomNumber + 20) {
                        tvMessage.setText("המספר קטן מדי!" + "קר");
                    }
                    if (currentIntNumber < randomNumber + 20) {
                        tvMessage.setText("המספר קטן מדי!" + "קפוא");
                    }
                    tvMessage.setTextColor(Color.RED);
                } else if (currentIntNumber > randomNumber && counter <= 10) {

                    if (currentIntNumber <= randomNumber + 5) {
                        tvMessage.setText("המספר גדול מדי!" + "רותח");
                    }
                    if (currentIntNumber <= randomNumber + 10) {
                        tvMessage.setText("המספר גדול מדי!" + "חם");
                    }
                    if (currentIntNumber <= randomNumber + 20) {
                        tvMessage.setText("המספר גדול מדי!" + "קר");
                    }
                    if (currentIntNumber < randomNumber + 20) {
                        tvMessage.setText("המספר גדול מדי!" + "קפוא");
                    }
                    tvMessage.setTextColor(Color.RED);
                } else if (currentIntNumber == randomNumber && counter <= 10) {
                    tvMessage.setText("כל הכבוד! הצלחת!");
                    tvMessage.setTextColor(Color.GREEN);
                    ivLogo.setVisibility(View.VISIBLE);
                    btnPlus.setEnabled(false);
                    btnMinus.setEnabled(false);
                    btnCheck.setEnabled(false);
                    btnPlus10.setEnabled(false);
                    btnMinus10.setEnabled(false);
                } else if (counter > 10) {
                    tvMessage.setText("לא הצלחת בתום 10 נסיונות");
                    tvMessage.setTextColor(Color.GREEN);
                    btnPlus.setEnabled(false);
                    btnMinus.setEnabled(false);
                    btnCheck.setEnabled(false);
                    btnPlus10.setEnabled(false);
                    btnMinus10.setEnabled(false);
                }
            }
        });
        btnNewGame.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                newGame();
            }
        });

        Page1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(MainActivity.this, MainActivity3.class);
                startActivity(intent);
            }
        });

        Page2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(MainActivity.this, MainActivity2.class);
                startActivity(intent);
            }
        });
    }
}




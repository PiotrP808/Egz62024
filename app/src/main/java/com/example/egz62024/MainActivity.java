package com.example.egz62024;

import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class MainActivity extends AppCompatActivity {

    private static final int DICE_COUNT = 5;

    private final List<ImageView> diceImageViews = new ArrayList<>();
    private final int[] diceDrawables = {
            R.drawable.k1,
            R.drawable.k2,
            R.drawable.k3,
            R.drawable.k4,
            R.drawable.k5,
            R.drawable.k6
    };

    private TextView tvRollScore;
    private TextView tvGameScore;
    private int gameScore = 0;
    private final Random random = new Random();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        tvRollScore = findViewById(R.id.tvRollScore);
        tvGameScore = findViewById(R.id.tvGameScore);
        Button btnRoll = findViewById(R.id.btnRoll);
        Button btnReset = findViewById(R.id.btnReset);

        diceImageViews.add(findViewById(R.id.ivDice1));
        diceImageViews.add(findViewById(R.id.ivDice2));
        diceImageViews.add(findViewById(R.id.ivDice3));
        diceImageViews.add(findViewById(R.id.ivDice4));
        diceImageViews.add(findViewById(R.id.ivDice5));

        resetGame();

        btnRoll.setOnClickListener(v -> rollDice());
        btnReset.setOnClickListener(v -> resetGame());
    }

    private List<Integer> drawDice(int count) {
        List<Integer> rolls = new ArrayList<>();
        for (int i = 0; i < count; i++) {
            rolls.add(random.nextInt(6) + 1);
        }
        return rolls;
    }

    private int calculatePoints(List<Integer> rolls) {
        int[] counts = new int[7];
        for (int value : rolls) {
            if (value >= 1 && value <= 6) {
                counts[value]++;
            }
        }

        int points = 0;
        for (int pip = 1; pip <= 6; pip++) {
            if (counts[pip] >= 2) {
                points += pip * counts[pip];
            }
        }
        return points;
    }

    private void rollDice() {
        List<Integer> rolls = drawDice(DICE_COUNT);

        for (int i = 0; i < DICE_COUNT; i++) {
            int pip = rolls.get(i);
            diceImageViews.get(i).setImageResource(diceDrawables[pip - 1]);
        }

        int rollScore = calculatePoints(rolls);
        gameScore += rollScore;

        tvRollScore.setText("Wynik tego losowania: " + rollScore);
        tvGameScore.setText("Wynik gry: " + gameScore);
    }

    private void resetGame() {
        gameScore = 0;
        for (ImageView imageView : diceImageViews) {
            imageView.setImageResource(R.drawable.question);
        }
        tvRollScore.setText("Wynik tego losowania: 0");
        tvGameScore.setText("Wynik gry: 0");
    }
}
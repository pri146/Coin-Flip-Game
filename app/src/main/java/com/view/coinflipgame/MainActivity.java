package com.view.coinflipgame;


import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import java.util.Random;

public class MainActivity extends AppCompatActivity {

    Button buttonFlip;
    ImageView imageCoin;
    TextView textResult;

    Random random;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        buttonFlip = findViewById(R.id.buttonFlip);
        imageCoin = findViewById(R.id.imageCoin);
        textResult = findViewById(R.id.textResult);

        random = new Random();

        buttonFlip.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                int flip = random.nextInt(2); // 0 or 1

                if (flip == 0) {
                    imageCoin.setImageResource(R.drawable.heads);
                    textResult.setText("It's Heads!");
                } else {
                    imageCoin.setImageResource(R.drawable.tails);
                    textResult.setText("It's Tails!");
                }
            }
        });
    }
}

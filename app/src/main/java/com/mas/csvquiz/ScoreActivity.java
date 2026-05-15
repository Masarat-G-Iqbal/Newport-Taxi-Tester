package com.mas.csvquiz;

import android.os.Bundle;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;

public class ScoreActivity extends AppCompatActivity {

    LinearLayout container;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_score);
        container = findViewById(R.id.scoresContainer);

        loadAndDisplayScores();
    }

    private void loadAndDisplayScores() {
        File file = new File(getFilesDir(), "scores.csv");
        if (!file.exists()) return;

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
             //   if (parts.length < 3) continue;
             //   if (parts.length < 4) continue;
                if (parts.length < 3) continue;
              //  String name = parts[0];
                String topic = parts[0]; //score moved down to make room for topic
                String score = parts[1];
                String date = parts[2];

                TextView tv = new TextView(this);
             //   tv.setText(name + " — " + score + " pts — " + date);
             //   tv.setText("name:"+name + "— topic:" + topic + "— score: " + score + "— date:" + date);
                tv.setText("topic:" + topic + "— score: " + score + "— date:" + date);
                tv.setTextSize(18);
                container.addView(tv);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}

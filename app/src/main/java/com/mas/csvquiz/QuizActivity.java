package com.mas.csvquiz;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class QuizActivity extends AppCompatActivity {

   // TextView tvQuestion, tvTimer, tvProgress; //timer removed
    TextView tvQuestion, tvProgress;
    Button opt1, opt2, opt3, opt4, btnNext,btnPrevious;

    List<Question> questions;
    int currentIndex = 0;
    int score = 0;
   // String username;
    //CountDownTimer timer;
    String topicTitle;
   // final long TIME_PER_QUESTION_MS = 20000; // 20 seconds

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_quiz);

        tvQuestion = findViewById(R.id.tvQuestion);
      //  tvTimer = findViewById(R.id.tvTimer); //timer removed
        tvProgress = findViewById(R.id.tvProgress);
        opt1 = findViewById(R.id.opt1);
        opt2 = findViewById(R.id.opt2);
        opt3 = findViewById(R.id.opt3);
        opt4 = findViewById(R.id.opt4);
        btnNext = findViewById(R.id.btnNext);
        btnPrevious = findViewById(R.id.btnPrevious);
    //    username = getIntent().getStringExtra("username");
        String fileName = getIntent().getStringExtra("csvFile");
       // String topicTitle = getIntent().getStringExtra("topicTitle");
        topicTitle = getIntent().getStringExtra("topicTitle");
        setTitle(topicTitle);

        questions = loadQuestionsFromCSV(fileName);

     //   questions = loadQuestionsFromCSV();
      //  Collections.shuffle(questions);

        setOptionListeners();
        showQuestion();
    }

    private void setOptionListeners() {
        View.OnClickListener listener = new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                //stopTimer();
                int chosen = -1;
                if (v == opt1) chosen = 0;
                else if (v == opt2) chosen = 1;
                else if (v == opt3) chosen = 2;
                else if (v == opt4) chosen = 3;

                checkAnswer(chosen);
            }
        };
        opt1.setOnClickListener(listener);
        opt2.setOnClickListener(listener);
        opt3.setOnClickListener(listener);
        opt4.setOnClickListener(listener);

        btnNext.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                currentIndex++;
                if (currentIndex >= questions.size()) {
                    endQuiz();
                } else {
                    showQuestion();
                }
            }
        });
        Button btnPrevious = findViewById(R.id.btnPrevious);
        btnPrevious.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (currentIndex > 0) {
                    currentIndex--;
                    showQuestion();
                } else {
                    Toast.makeText(QuizActivity.this, "This is the first question", Toast.LENGTH_SHORT).show();
                }
            }
        });

    }
    //private List<Question> loadQuestionsFromCSV() {
    private List<Question> loadQuestionsFromCSV(String fileName) {
        List<Question> list = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(
             //   new InputStreamReader(getAssets().open("questions.csv")))) {
                new InputStreamReader(getAssets().open(fileName)))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (line.trim().isEmpty()) continue;
                // simple split, won't handle quoted commas
                String[] parts = line.split(",");
                if (parts.length < 5) continue; // need at least question + 3 options + index

                String qText = parts[0];
                List<String> opts = new ArrayList<>();
                // options are in parts[1..n-1]
                for (int i = 1; i < parts.length - 1; i++) {
                    if (!parts[i].isEmpty()) opts.add(parts[i]);
                }
                int correctIdxRaw;
                try {
                    correctIdxRaw = Integer.parseInt(parts[parts.length - 1]);
                } catch (NumberFormatException e) {
                    continue; // skip malformed
                }
                int correct0based = correctIdxRaw - 1;
                // defend against malformed index
                if (correct0based < 0 || correct0based >= opts.size()) continue;

                list.add(new Question(qText, opts, correct0based));
            }
        } catch (IOException e) {
            e.printStackTrace();
           // Toast.makeText(this, "Failed to load questions", Toast.LENGTH_LONG).show();
        }
        return list;
    }

    private void showQuestion() {
        if (currentIndex >= questions.size()) return;
        Question q = questions.get(currentIndex);
        tvQuestion.setText(q.question);
        tvProgress.setText((currentIndex + 1) + " / " + questions.size());

        // Set options; hide 4th if absent
        opt1.setText(q.options.size() > 0 ? q.options.get(0) : "");
        opt2.setText(q.options.size() > 1 ? q.options.get(1) : "");
        opt3.setText(q.options.size() > 2 ? q.options.get(2) : "");
        if (q.options.size() > 3) {
            opt4.setVisibility(View.VISIBLE);
            opt4.setText(q.options.get(3));
        } else {
            opt4.setVisibility(View.GONE);
        }

        // re-enable buttons
        enableOptionButtons(true);
        btnNext.setEnabled(false);
        btnPrevious.setEnabled(currentIndex > 0);
        //startTimer();
    }

    private void enableOptionButtons(boolean enabled) {
        opt1.setEnabled(enabled);
        opt2.setEnabled(enabled);
        opt3.setEnabled(enabled);
        opt4.setEnabled(enabled);
    }

    private void checkAnswer(int chosenIndex) {
        Question q = questions.get(currentIndex);
        if (chosenIndex == q.correctIndex) {
            score++;
            Toast.makeText(this, "Correct!", Toast.LENGTH_SHORT).show();
        } else {
            String correct = q.options.get(q.correctIndex);
            Toast.makeText(this, "Wrong — correct: " + correct, Toast.LENGTH_SHORT).show();
        }
        enableOptionButtons(false);
        btnNext.setEnabled(true);
        btnPrevious.setEnabled(currentIndex > 0);
    }

    private void endQuiz() {
        saveScore(score);
        Intent i = new Intent(this, ScoreActivity.class);
        i.putExtra("justFinishedScore", score);
        startActivity(i);
        finish();
    }

    private void saveScore(int score) {
        File file = new File(getFilesDir(), "scores.csv");
        try (FileWriter writer = new FileWriter(file, true)) {
            String date = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(new Date());
              writer.append(topicTitle).append(",")
                    .append(String.valueOf(score)).append(",")
                    .append(date).append("\n");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

 //   @Override
 //   protected void onDestroy() {
  //      super.onDestroy();
      //  stopTimer();
 //   }
//}
// timer removed for stress free learning purposes
 //<TextView
//android:id="@+id/tvTimer"
//android:layout_width="wrap_content"
//android:layout_height="wrap_content"
//android:text="Time: 20"
//android:layout_marginTop="8dp"/>

    //  private void startTimer() {
    //    stopTimer();
    //  timer = new CountDownTimer(TIME_PER_QUESTION_MS, 1000) {
    //    @Override
    //  public void onTick(long millisUntilFinished) {
    //    tvTimer.setText("Time: " + (millisUntilFinished / 1000));
    //         }

    //         @Override
    //         public void onFinish() {
    //              tvTimer.setText("Time: 0");
    //              Toast.makeText(QuizActivity.this, "Time's up!", Toast.LENGTH_SHORT).show();
    //            enableOptionButtons(false);
    //             btnNext.setEnabled(true);
}
//   }.start();
//    }

//    private void stopTimer() {
//      if (timer != null) {
//        timer.cancel();
//      timer = null;
//    }
//  }
//private void endQuiz() {
//   stopTimer();
//   saveScore(username, score);
//    saveScore(score);
//    Intent i = new Intent(this, ScoreActivity.class);
//    i.putExtra("justFinishedScore", score);
//    startActivity(i);
//   finish();
//}
//private void saveScore(String username, int score) {
//    File file = new File(getFilesDir(), "scores.csv");
//    try (FileWriter writer = new FileWriter(file, true)) {
//        String date = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(new Date());
        //  writer.append(username).append(",")
//        writer.append(topicTitle).append(",")
//                .append(String.valueOf(score)).append(",")
//                .append(date).append("\n");
//    } catch (IOException e) {
//        e.printStackTrace();
//    }
//}
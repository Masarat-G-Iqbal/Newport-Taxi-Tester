package com.mas.csvquiz;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    EditText nameInput;
    Button btnTopic1, btnTopic2, btnTopic3, btnTopic4, btnScores;
   // Button btnTopic1, btnTopic2, btnTopic3, btnTopic4, btnScores,startBtn;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        //add buttons here
        btnTopic1 = findViewById(R.id.btn_Policy);
        btnTopic2 = findViewById(R.id.btn_conduct);
        btnTopic3 = findViewById(R.id.btn_driver);
        btnTopic4 = findViewById(R.id.btn_vehicle);
        btnScores = findViewById(R.id.buttonScores);
        btnTopic1.setOnClickListener(v -> startQuiz("policy.csv", "Taxi and Private Hire Policy"));
        btnTopic2.setOnClickListener(v -> startQuiz("codeofconduct.csv", "Taxi/Private Hire Driver Code of Conduct"));
        btnTopic3.setOnClickListener(v -> startQuiz("driverconditions.csv", "Private Hire Driver Conditions"));
        btnTopic4.setOnClickListener(v -> startQuiz("vehiclelicence.csv", "Private Hire Vehicle Licence Conditions"));

        btnScores.setOnClickListener(v -> startActivity(new Intent(MainActivity.this, ScoreActivity.class)));
    }

    private void startQuiz(String fileName, String topicTitle) {
        Intent i = new Intent(MainActivity.this, QuizActivity.class);
        i.putExtra("csvFile", fileName);
        i.putExtra("topicTitle", topicTitle);
        startActivity(i);
    }
}
       // nameInput = findViewById(R.id.editName);
      //  startBtn = findViewById(R.id.buttonStart);
        //btnScores = findViewById(R.id.buttonScores);

       // startBtn.setOnClickListener(new View.OnClickListener() {
         //   @Override
           // public void onClick(View v) {
             //   String name = nameInput.getText().toString().trim();
               // if (name.isEmpty()) name = "Player";
             //   Intent i = new Intent(MainActivity.this, QuizActivity.class);
            //    i.putExtra("username", name);
            //    startActivity(i);
          //  }
       // });

    //    btnScores.setOnClickListener(new View.OnClickListener() {
     //       @Override
     //       public void onClick(View v) {
     //           startActivity(new Intent(MainActivity.this, ScoreActivity.class));
     //       }
    //    });

  //  }
//}

// old code
//<?xml version="1.0" encoding="utf-8"?>
//<LinearLayout xmlns:android="http://schemas.android.com/apk/res/android"
//    android:orientation="vertical"
//    android:padding="24dp"
//    android:layout_width="match_parent"
//    android:layout_height="match_parent">
//
//    <EditText
//        android:id="@+id/editName"
//        android:layout_width="match_parent"
//        android:layout_height="wrap_content"
//        android:hint="Your name"/>
//
//    <Button
//        android:id="@+id/buttonStart"
//        android:layout_width="match_parent"
//        android:layout_height="wrap_content"
//        android:text="Start Quiz"
//        android:layout_marginTop="16dp"/>
//
//    <Button
//        android:id="@+id/buttonScores"
//        android:layout_width="match_parent"
//        android:layout_height="wrap_content"
//        android:text="View Scores"
//        android:layout_marginTop="8dp"/>
//
//</LinearLayout>
package com.example.languageapp;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import com.example.languageapp.data.LocalStorage;
import com.example.languageapp.models.UserProgress;

public class MainActivity extends AppCompatActivity {

    private Button btnVocabulary, btnGrammar, btnDailyLesson, btnQuiz;
    private TextView tvProgress;
    private LocalStorage localStorage;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        btnVocabulary = findViewById(R.id.btnVocabulary);
        btnGrammar = findViewById(R.id.btnGrammar);
        btnDailyLesson = findViewById(R.id.btnDailyLesson);
        btnQuiz = findViewById(R.id.btnQuiz);
        tvProgress = findViewById(R.id.tvProgress);

        localStorage = new LocalStorage(this);
        updateProgressUI();

        btnVocabulary.setOnClickListener(v ->
                startActivity(new Intent(this, VocabularyActivity.class)));

        btnGrammar.setOnClickListener(v ->
                startActivity(new Intent(this, GrammarActivity.class)));

        btnDailyLesson.setOnClickListener(v ->
                startActivity(new Intent(this, FlashcardActivity.class)));

        btnQuiz.setOnClickListener(v ->
                startActivity(new Intent(this, QuizActivity.class)));
    }

    @Override
    protected void onResume() {
        super.onResume();
        updateProgressUI();
    }

    private void updateProgressUI() {
        UserProgress progress = localStorage.loadProgress();
        String text = "Progress: " +
                progress.getTotalWordsLearned() + " words, " +
                progress.getTotalQuizzesTaken() + " quizzes";
        tvProgress.setText(text);
    }
}

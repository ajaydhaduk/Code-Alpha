package com.example.languageapp;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.widget.Button;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;

import com.example.languageapp.data.LocalStorage;
import com.example.languageapp.models.QuizQuestion;
import com.example.languageapp.models.UserProgress;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class QuizActivity extends AppCompatActivity {

    private TextView tvQuestion, tvFeedback;
    private RadioGroup rgOptions;
    private RadioButton rb1, rb2, rb3, rb4;
    private Button btnSubmit;
    private List<QuizQuestion> questions;
    private int currentIndex = 0;
    private int correctCount = 0;

    private LocalStorage localStorage;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_quiz);

        tvQuestion = findViewById(R.id.tvQuizQuestion);
        tvFeedback = findViewById(R.id.tvQuizFeedback);
        rgOptions = findViewById(R.id.rgOptions);
        rb1 = findViewById(R.id.rbOption1);
        rb2 = findViewById(R.id.rbOption2);
        rb3 = findViewById(R.id.rbOption3);
        rb4 = findViewById(R.id.rbOption4);
        btnSubmit = findViewById(R.id.btnSubmitAnswer);

        localStorage = new LocalStorage(this);

        questions = loadQuestions();
        showQuestion();

        btnSubmit.setOnClickListener(v -> checkAnswer());
    }

    private List<QuizQuestion> loadQuestions() {
        List<QuizQuestion> list = new ArrayList<>();

        list.add(new QuizQuestion(
                "q1",
                "What is the translation of 'Hello' in Hindi?",
                Arrays.asList("नमस्ते", "धन्यवाद", "सुप्रभात", "अलविदा"),
                0
        ));

        list.add(new QuizQuestion(
                "q2",
                "What does 'धन्यवाद' mean?",
                Arrays.asList("Good morning", "Good night", "Thank you", "Sorry"),
                2
        ));

        list.add(new QuizQuestion(
                "q3",
                "What is the meaning of 'सुप्रभात'?",
                Arrays.asList("Good evening", "Good morning", "Hello", "Please"),
                1
        ));

        return list;
    }

    private void showQuestion() {
        if (currentIndex >= questions.size()) {
            endQuiz();
            return;
        }
        QuizQuestion q = questions.get(currentIndex);
        tvQuestion.setText(q.getQuestionText());
        rb1.setText(q.getOptions().get(0));
        rb2.setText(q.getOptions().get(1));
        rb3.setText(q.getOptions().get(2));
        rb4.setText(q.getOptions().get(3));
        rgOptions.clearCheck();
        tvFeedback.setText("");
    }

    private void checkAnswer() {
        int checkedId = rgOptions.getCheckedRadioButtonId();
        if (checkedId == -1) {
            Toast.makeText(this, "Please select an answer", Toast.LENGTH_SHORT).show();
            return;
        }

        int selectedIndex;
        if (checkedId == R.id.rbOption1) selectedIndex = 0;
        else if (checkedId == R.id.rbOption2) selectedIndex = 1;
        else if (checkedId == R.id.rbOption3) selectedIndex = 2;
        else selectedIndex = 3;

        QuizQuestion q = questions.get(currentIndex);
        if (selectedIndex == q.getCorrectIndex()) {
            tvFeedback.setText("Correct!");
            correctCount++;
        } else {
            String correctText = q.getOptions().get(q.getCorrectIndex());
            tvFeedback.setText("Incorrect. Correct answer: " + correctText);
        }

        currentIndex++;
        if (currentIndex < questions.size()) {
            tvFeedback.postDelayed(this::showQuestion, 1000);
        } else {
            tvFeedback.postDelayed(this::endQuiz, 1000);
        }
    }

    private void endQuiz() {
        String result = "Quiz finished. Score: " + correctCount + " / " + questions.size();
        tvFeedback.setText(result);

        // Update progress
        UserProgress progress = localStorage.loadProgress();
        progress.setTotalQuizzesTaken(progress.getTotalQuizzesTaken() + 1);
        progress.setTotalCorrectAnswers(progress.getTotalCorrectAnswers() + correctCount);
        localStorage.saveProgress(progress);
    }
}

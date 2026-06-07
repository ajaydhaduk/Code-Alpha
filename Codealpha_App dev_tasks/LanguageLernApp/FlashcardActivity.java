package com.example.languageapp;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import com.example.languageapp.models.WordItem;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class FlashcardActivity extends AppCompatActivity {

    private TextView tvWord, tvTranslation, tvPronunciation;
    private Button btnNext;
    private List<WordItem> flashcards;
    private Random random = new Random();
    private int currentIndex = -1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_flashcard);

        tvWord = findViewById(R.id.tvFlashcardWord);
        tvTranslation = findViewById(R.id.tvFlashcardTranslation);
        tvPronunciation = findViewById(R.id.tvFlashcardPronunciation);
        btnNext = findViewById(R.id.btnNextFlashcard);

        flashcards = loadFlashcards();
        showRandomCard();

        btnNext.setOnClickListener(v -> showRandomCard());
    }

    private List<WordItem> loadFlashcards() {
        List<WordItem> list = new ArrayList<>();
        list.add(new WordItem("1", "I am a student", "मैं विद्यार्थी हूँ", "main vidyarthi hoon", "sentence"));
        list.add(new WordItem("2", "Where are you from?", "आप कहाँ से हैं?", "aap kahaan se hain?", "sentence"));
        list.add(new WordItem("3", "This is my friend", "यह मेरा दोस्त है", "yah mera dost hai", "sentence"));
        return list;
    }

    private void showRandomCard() {
        if (flashcards.isEmpty()) return;
        int newIndex = random.nextInt(flashcards.size());
        currentIndex = newIndex;
        WordItem item = flashcards.get(currentIndex);
        tvWord.setText(item.getWord());
        tvTranslation.setText(item.getTranslation());
        tvPronunciation.setText(item.getPronunciation());
    }
}

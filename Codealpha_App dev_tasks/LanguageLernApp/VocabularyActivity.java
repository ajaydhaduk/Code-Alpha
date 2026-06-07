public class VocabularyActivity {
    
}
package com.example.languageapp;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.os.Bundle;

import com.example.languageapp.models.WordItem;

import java.util.ArrayList;
import java.util.List;

public class VocabularyActivity extends AppCompatActivity {

    private RecyclerView rvWords;
    private WordsAdapter adapter;
    private List<WordItem> words;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_vocabulary);

        rvWords = findViewById(R.id.rvWords);
        rvWords.setLayoutManager(new LinearLayoutManager(this));

        words = loadSampleWords();
        adapter = new WordsAdapter(words);
        rvWords.setAdapter(adapter);
    }

    private List<WordItem> loadSampleWords() {
        List<WordItem> list = new ArrayList<>();
        list.add(new WordItem("1", "Hello", "नमस्ते", "na-mas-te", "vocabulary"));
        list.add(new WordItem("2", "Thank you", "धन्यवाद", "dhanyavaad", "vocabulary"));
        list.add(new WordItem("3", "Good morning", "सुप्रभात", "su-prabhat", "vocabulary"));
        return list;
    }
}


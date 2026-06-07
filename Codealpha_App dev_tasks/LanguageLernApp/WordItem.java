package com.example.languageapp.models;

public class WordItem {
    private String id;
    private String word;
    private String translation;
    private String pronunciation; // e.g. phonetic text
    private String category;      // vocabulary / grammar / phrase

    public WordItem() {
        // Required empty constructor for Firebase
    }

    public WordItem(String id, String word, String translation,
                    String pronunciation, String category) {
        this.id = id;
        this.word = word;
        this.translation = translation;
        this.pronunciation = pronunciation;
        this.category = category;
    }

    public String getId() { return id; }
    public String getWord() { return word; }
    public String getTranslation() { return translation; }
    public String getPronunciation() { return pronunciation; }
    public String getCategory() { return category; }

    public void setId(String id) { this.id = id; }
    public void setWord(String word) { this.word = word; }
    public void setTranslation(String translation) { this.translation = translation; }
    public void setPronunciation(String pronunciation) { this.pronunciation = pronunciation; }
    public void setCategory(String category) { this.category = category; }
}

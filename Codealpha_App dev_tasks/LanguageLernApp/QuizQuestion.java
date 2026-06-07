package com.example.languageapp.models;

import java.util.List;

public class QuizQuestion {
    private String id;
    private String questionText;
    private List<String> options;
    private int correctIndex;

    public QuizQuestion() {}

    public QuizQuestion(String id, String questionText,
                        List<String> options, int correctIndex) {
        this.id = id;
        this.questionText = questionText;
        this.options = options;
        this.correctIndex = correctIndex;
    }

    public String getId() { return id; }
    public String getQuestionText() { return questionText; }
    public List<String> getOptions() { return options; }
    public int getCorrectIndex() { return correctIndex; }

    public void setId(String id) { this.id = id; }
    public void setQuestionText(String questionText) { this.questionText = questionText; }
    public void setOptions(List<String> options) { this.options = options; }
    public void setCorrectIndex(int correctIndex) { this.correctIndex = correctIndex; }
}

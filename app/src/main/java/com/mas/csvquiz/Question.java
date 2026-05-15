package com.mas.csvquiz;

import java.util.List;

public class Question {
    public String question;
    public List<String> options; // 3 or 4 options
    public int correctIndex; // 0-based

    public Question(String question, List<String> options, int correctIndex) {
        this.question = question;
        this.options = options;
        this.correctIndex = correctIndex;
    }
}

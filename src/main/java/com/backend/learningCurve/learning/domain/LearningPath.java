package com.backend.learningCurve.learning.domain;

public class LearningPath {

    private final String title;
    private final String description;
    public LearningPath(String title, String description){
        this.description = description;
        this.title = title;
    }
    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

}

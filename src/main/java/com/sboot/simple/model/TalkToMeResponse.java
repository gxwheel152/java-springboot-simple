package com.sboot.simple.model;

public class TalkToMeResponse {
    private String message;
    private String englishTranslation;
    private String originalLanguage;


    // Constructor
    public TalkToMeResponse(String message, String englishTranslation, String originalLanguage) {
        this.message = message;
        this.englishTranslation = englishTranslation;
        this.originalLanguage = originalLanguage;
    }

    // Getter
    public String getMessage() {
        return message;
    }

    public String getEnglishTranslation() {
        return englishTranslation;
    }

    public String getOriginalLanguage() {
        return originalLanguage;
    }
    
    // Setter (optional, useful if you want mutability)
    public void setMessage(String message) {
        this.message = message;
    }

    public void setEnglishTranslation(String englishTranslation) {
    	this.englishTranslation = englishTranslation;
    }

    public void setOriginalLanguage(String originalLanguage) {
    	this.originalLanguage = originalLanguage;
    }
    
}
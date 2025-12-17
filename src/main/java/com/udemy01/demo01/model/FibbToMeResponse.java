package com.udemy01.demo01.model;

public class FibbToMeResponse {
    private int fibbNum;
    private int prevFibbNum;
    private int nextFibbNum;
    private String description;

    // Constructor
    public FibbToMeResponse(int fibbNum, int prevFibbNum, int nextFibbNum, String fibbDescription) {
        this.prevFibbNum = prevFibbNum;
        this.fibbNum = fibbNum;
        this.nextFibbNum = nextFibbNum;
        this.description = fibbDescription;
    }

    // Getters
    public int getFibbNum() {
        return fibbNum;
    }

    public int getPrevFibbNum() {
        return prevFibbNum;
    }

    public int getNextFibbNum() {
    	return nextFibbNum;
    }
    
    public String getFibbDescription() {
        return description;
    }

    // Setters (optional, useful if you want mutability)
    public void setFibbNum(int fibbNum) {
        this.fibbNum = fibbNum;
    }

    public void setPrevFibbNum(int prevFibbNum) {
        this.prevFibbNum = prevFibbNum;
    }

    public void setNextFibbNum(int nextFibbNum) {
    	this.nextFibbNum = nextFibbNum;
    }
    
    public void setDescription(String description) {
    	this.description = description;
    }

    
}
package com.sboot.simple.controller;

import java.util.concurrent.ThreadLocalRandom;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.sboot.simple.model.FibbToMeResponse;

@RestController
public class FibbSeqController {
	
	@GetMapping("fibb-to-me")	
    public FibbToMeResponse Fibb() {
    	int randomIndex = ThreadLocalRandom.current().nextInt(10);
    	String fibbDescription = "";
    	int fibbNum = 1;
    	int prevFibbNum = 0, prevIdx = randomIndex -1;
    	int nextFibbNum = 0, nextIdx = randomIndex +1;
    	int a = 1, b = 1; 
    	
    	for (int i = 0; i < 11; i++ ) {
    		if (i == prevIdx) {
    			prevFibbNum = a;
    		}
    		if (i == randomIndex) {
    			fibbNum = a;
    			fibbDescription = "Fibb sequence number is: " + i ;
    		}
    		if (i == nextIdx) {
    			nextFibbNum = a;
    			break;
    		}
    		int next = a + b;
    		a = b;
    		b = next;	
    	}
    	
        return new FibbToMeResponse(fibbNum, prevFibbNum, nextFibbNum, fibbDescription);
    }
}
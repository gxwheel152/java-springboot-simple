package com.udemy01.demo01.controller;

import java.util.concurrent.ThreadLocalRandom;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.udemy01.demo01.model.FibbToMeResponse;

@RestController
public class FibbSeqController {
	
	@GetMapping("fibb-to-me")	
    public FibbToMeResponse Fibb() {
    	int randomIndex = ThreadLocalRandom.current().nextInt(10);
    	System.out.println("random index 0 - 10: " + randomIndex);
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
    	
    	System.out.println("next Fibb Num: " + nextFibbNum);
        return new FibbToMeResponse(fibbNum, prevFibbNum, nextFibbNum, fibbDescription);
    }
}
package com.udemy01.demo01.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.udemy01.demo01.config.AppProperties;
import com.udemy01.demo01.model.TalkToMeResponse;

//import java.util.List;
import java.util.concurrent.ThreadLocalRandom;

@RestController
public class TalkToMeController {
	
	private final AppProperties appProperties;
	
	public TalkToMeController(AppProperties appProperties) {
		this.appProperties = appProperties;
	}
	
	@GetMapping("talk-to-me")
	public TalkToMeResponse Talk() {
		var phrases = appProperties.getTalkphrases();
		int randomIndex = ThreadLocalRandom.current().nextInt(phrases.size());
		String randomPhrase = phrases.get(randomIndex);
		return new TalkToMeResponse(randomPhrase);
	}
	
	
//	private static final List<String> TALK_PHRASES = List.of(
//			"Hallo Welt - ich bin da!",
//			"Guten Tag",
//			"Jawohl mein Schatz",
//			"Yeppers",
//			"12 Affen",
//			"Hej Hej", 
//			"Hi Y'all",
//			"See you at Noon"
//	);
//
//    @GetMapping("/talk-to-me")
//    public TalkToMeResponse Talk() {
//    	int randomIndex = ThreadLocalRandom.current().nextInt(TALK_PHRASES.size());
//    	String randomPhrase = TALK_PHRASES.get(randomIndex);
//        return new TalkToMeResponse(randomPhrase);
//    }
}
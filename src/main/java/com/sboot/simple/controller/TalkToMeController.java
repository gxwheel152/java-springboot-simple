package com.sboot.simple.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.sboot.simple.model.TalkToMeResponse;

import java.util.concurrent.ThreadLocalRandom;

@RestController
public class TalkToMeController {

    private static final String[][] TALK_PHRASES = {
            {"Hallo Welt - ich bin da!", "Hello World - I am here!", "German"},
            {"Guten Tag", "Good day", "German"},
            {"Jawohl mein Schatz", "Yes indeed my darling", "German"},
            {"Yeppers", "Yeppers", "English"},
            {"12 Affen", "12 Monkeys", "German"},
            {"Hej Hej", "Hey Hey", "Swedish"},
            {"Hi Y'all", "Hi Y'all", "English"},
            {"See you at Noon", "See you at Noon", "English"},
            {"L'esprit de l'escalier", "The wit of the staircase (thinking of perfect reply too late)", "French"},
            {"Koi No Yokan", "The sense upon meeting someone that you will fall in love", "Japanese"},
            {"Pana Po'o", "Scratching your head to remember something", "Hawaiian"},
            {"Komorebi", "Sunlight filtering through trees", "Japanese"},
            {"Fernweh", "An ache to travel/explore distant places", "German"},
            {"Meraki", "Doing something with soul, creativity, or love", "Greek"},
            {"Zhaghzhagh", "The chattering of teeth from cold or anger", "Persian"},
            {"Slampadato", "Addicted to UV tanning", "Italian"},
            {"Buena onda", "Good vibes", "Spanish"},
            {"Bajar un cambio", "Slow down/take it easy", "Spanish"},
            {"Estoy enganchado", "I'm hooked/addicted", "Spanish"},
            {"Aapka Swagat Hai", "You are welcome", "Hindi"},
            {"Kya Haal Hai?", "How are you?", "Hindi"},
            {"Aaste ladies Kole bachcha", "Slowly ladies, there's a child", "Bengali"},
            {"Fatiye diyeche", "He/she has messed it up", "Bengali"}
        };	

    @GetMapping("/talk-to-me")
    public TalkToMeResponse talk() {
    	int randomIndex = ThreadLocalRandom.current().nextInt(TALK_PHRASES.length);
    	String[] randomPhrase = TALK_PHRASES[randomIndex];
        return new TalkToMeResponse(randomPhrase[0], randomPhrase[1], randomPhrase[2]);
    }

}
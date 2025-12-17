package com.udemy01.demo01.config;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@ConfigurationProperties(prefix = "app")
public class AppProperties {

    private List<String> talkphrases;

    public List<String> getTalkphrases() {
//    	System.out.println(talkphrases);
        return talkphrases;
    }

    public void setTalkphrases(List<String> talkphrases) {
        this.talkphrases = talkphrases;
    }
}

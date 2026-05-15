package com.fitness.activityservice;

import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

@Configuration
public class Debugger {

    @Autowired
    private org.springframework.core.env.Environment env;

    @PostConstruct
    public void checkConfig() {
        System.out.println("URI: " + env.getProperty("spring.data.mongodb.uri"));
        System.out.println("DB: " + env.getProperty("spring.data.mongodb.database"));
    }

    @Bean
    CommandLineRunner checkMongoDb(MongoTemplate mongoTemplate) {
        return args -> {
            System.out.println("Connected DB: " + mongoTemplate.getDb().getName());
        };
    }

    public static void main (String[] args){
        List<Integer> arr = Arrays.asList(10, 20, 30, 40);
        Integer n = 45;
        Integer ans = arr.stream().filter(x -> x == n ? true : false).findFirst().orElse(null);
        Integer ans2 = arr.stream().min(Comparator.comparing(x -> Math.abs(x - n))).orElse(null);
        System.out.println(ans);
        System.out.println(ans2);
    }

}

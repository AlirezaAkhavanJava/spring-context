package com.me.containers;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.springframework.stereotype.Component;

@Component
public class BugReport {

    @PostConstruct
    public void bugCreated(){
        System.out.println("There is a bug here");
    }

    @PreDestroy
    public void bugDead(){
        System.out.println("We killed the bug");
    }
}

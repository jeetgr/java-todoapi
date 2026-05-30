package com.jeetgr.todoapi.service;

import org.springframework.stereotype.Service;

@Service
public class TodoService {

    public String getWelcomeMessage() {
        return "Todo API is up and running!";
    }
}

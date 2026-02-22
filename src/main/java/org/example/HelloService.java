package org.example;

import org.springframework.beans.factory.annotation.Autowired;

public class HelloService {
    private String message;

    @Autowired
    public HelloService(String message) {
        this.message = message;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public void sayHello() {
        System.out.println("Message: " + message);
    }
}

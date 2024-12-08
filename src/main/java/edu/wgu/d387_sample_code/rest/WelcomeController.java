package edu.wgu.d387_sample_code.rest;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.*;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

@RestController
@CrossOrigin(origins = "http://localhost:4200")
public class WelcomeController {

    @GetMapping("/welcome")
    public List<String> getWelcomeMessages() {
        ExecutorService executor = Executors.newFixedThreadPool(2);
        List<String> messages = new ArrayList<>();

        // Thread for English message
        executor.submit(() -> {
            Locale locale = new Locale("en", "US");
            ResourceBundle bundle = ResourceBundle.getBundle("messagesBundle", locale);
            messages.add(bundle.getString("welcomeMessage"));
        });

        // Thread for French message
        executor.submit(() -> {
            Locale locale = new Locale("fr", "CA");
            ResourceBundle bundle = ResourceBundle.getBundle("messagesBundle", locale);
            messages.add(bundle.getString("welcomeMessage"));
        });

        executor.shutdown();
        return messages;
    }
}


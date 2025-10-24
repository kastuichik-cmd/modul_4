package com.service.message.runner;

import com.service.message.service.MessageService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class StartupRunner implements CommandLineRunner {

    private final MessageService messageService;

    public StartupRunner(MessageService messageService) {
        this.messageService = messageService;
    }

    @Override
    public void run(String... args) throws Exception {
        String msg = messageService.getMessage();
        System.out.println("StartupRunner: сообщение из MessageService - " + msg);
    }
}

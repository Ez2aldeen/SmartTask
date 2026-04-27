package com.smarttask.task_service;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean; // تأكد من وجود هذا السطر
import org.springframework.web.client.RestTemplate; // تأكد من وجود هذا السطر

@SpringBootApplication
public class TaskServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(TaskServiceApplication.class, args);
    }

    // --- أضف الكود التالي هنا ---
    @Bean
    public RestTemplate restTemplate() {
        return new RestTemplate();
    }
    // ----------------------------
}
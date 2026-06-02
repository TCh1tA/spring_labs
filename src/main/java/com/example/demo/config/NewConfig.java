package com.example.demo.config;

import com.example.demo.service.SmsService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class NewConfig {

    @Bean
    public SmsService smsService() {
        return new SmsService();
    }
}
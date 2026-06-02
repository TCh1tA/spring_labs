package com.example.demo.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class NotificationManager {
    private final Map<String, MessageService> serviceMap;

    @Autowired
    public NotificationManager(Map<String, MessageService> serviceMap) {
        this.serviceMap = serviceMap;
    }

    public void notify(String message, String recipient, String... serviceTypes) {
        if (serviceTypes.length == 0) {
            serviceMap.values().forEach(service -> service.sendMessage(message, recipient));
        } else {
            for (String type : serviceTypes) {
                MessageService service = serviceMap.get(type);
                if (service != null) {
                    service.sendMessage(message, recipient);
                } else {
                    System.out.println("Service type: " + type + " is not found!");
                }
            }
        }
    }
}

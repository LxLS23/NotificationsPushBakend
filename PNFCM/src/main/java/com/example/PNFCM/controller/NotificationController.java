package com.example.PNFCM.controller;

import com.example.PNFCM.dto.NotificationRequest;
import com.example.PNFCM.service.FirebaseMessagingService;
import com.google.firebase.messaging.FirebaseMessagingException;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/notifications")
public class NotificationController {

    private final FirebaseMessagingService firebaseService;

    public NotificationController(FirebaseMessagingService firebaseService) {
        this.firebaseService = firebaseService;
    }

    @PostMapping("/send")
    public String send(@RequestBody NotificationRequest request)
            throws FirebaseMessagingException {
        return firebaseService.sendNotification(request);
    }
}

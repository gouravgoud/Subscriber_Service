package com.example.subscriber.service;

import org.springframework.data.redis.connection.Message;
import org.springframework.data.redis.connection.MessageListener;
import org.springframework.stereotype.Service;

@Service
public class MessageSubscriber implements MessageListener {

    private final String consumerName;

    public MessageSubscriber() {
        this.consumerName = "Consumer"; // Default name
    }

    public MessageSubscriber(String consumerName) {
        this.consumerName = consumerName;
    }

    @Override
    public void onMessage(Message message, byte[] pattern) {
        // Convert the message body from bytes to string
        String msg = new String(message.getBody());
        System.out.println(consumerName + " received: " + msg);
    }
}

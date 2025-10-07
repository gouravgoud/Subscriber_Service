package com.example.subscriber.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.redis.connection.RedisConnectionFactory;
import org.springframework.data.redis.listener.PatternTopic;
import org.springframework.data.redis.listener.RedisMessageListenerContainer;
import org.springframework.data.redis.listener.adapter.MessageListenerAdapter;

import com.example.subscriber.service.MessageSubscriber;

@Configuration
public class SubscriberConfig {

    @Bean
    RedisMessageListenerContainer container(RedisConnectionFactory connectionFactory,
                                            MessageListenerAdapter listenerAdapter1,
                                            MessageListenerAdapter listenerAdapter2,
                                            MessageListenerAdapter listenerAdapter3,
                                            MessageListenerAdapter listenerAdapter4,
                                            MessageListenerAdapter listenerAdapter5) {
        RedisMessageListenerContainer container = new RedisMessageListenerContainer();
        container.setConnectionFactory(connectionFactory);

        container.addMessageListener(listenerAdapter1, new PatternTopic("my-channel"));
        container.addMessageListener(listenerAdapter2, new PatternTopic("my-channel"));
        container.addMessageListener(listenerAdapter3, new PatternTopic("my-channel"));
        container.addMessageListener(listenerAdapter4, new PatternTopic("my-channel"));
        container.addMessageListener(listenerAdapter5, new PatternTopic("my-channel"));

        return container;
    }

    @Bean
    MessageListenerAdapter listenerAdapter1() {
        return new MessageListenerAdapter(new MessageSubscriber("Consumer1"), "onMessage");
    }

    @Bean
    MessageListenerAdapter listenerAdapter2() {
        return new MessageListenerAdapter(new MessageSubscriber("Consumer2"), "onMessage");
    }

    @Bean
    MessageListenerAdapter listenerAdapter3() {
        return new MessageListenerAdapter(new MessageSubscriber("Consumer3"), "onMessage");
    }

    @Bean
    MessageListenerAdapter listenerAdapter4() {
        return new MessageListenerAdapter(new MessageSubscriber("Consumer4"), "onMessage");
    }

    @Bean
    MessageListenerAdapter listenerAdapter5() {
        return new MessageListenerAdapter(new MessageSubscriber("Consumer5"), "onMessage");
    }
}

package com.rideshare.location_service.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.redis.connection.RedisConnectionFactory;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.data.redis.serializer.StringRedisSerializer;

@Configuration
public class RedisConfig {

    @Bean
    public RedisTemplate<String, String> redisTemplate(
            RedisConnectionFactory connectionFactory) {

        RedisTemplate<String, String> template = new RedisTemplate<>();
        template.setConnectionFactory(connectionFactory);

        //String seriliazers make data human0readable in Redis CLI
        template.setKeySerializer(new StringRedisSerializer());
        template.setValueSerializer(new StringRedisSerializer());
        template.setHashKeySerializer(new StringRedisSerializer());
        template.setHashValueSerializer(new StringRedisSerializer());

        return template;
    }
}

// RedisTemplate kya hai?
// 👉 Ye Spring ka class hai jo Java se Redis ke saath communicate karta hai.

// RedisConnectionFactory is responsible for creating and managing the connection between the Spring Boot application and the Redis server. RedisTemplate uses this connection to perform Redis operations.

// template.setConnectionFactory(connectionFactory);
// RedisTemplate ko Redis server ka connection de diya.
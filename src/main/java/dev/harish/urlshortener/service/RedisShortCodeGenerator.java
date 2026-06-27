package dev.harish.urlshortener.service;

import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;

@Service
public class RedisShortCodeGenerator implements ShortCodeGenerator {
    private static final String COUNTER_KEY = "url-shortener:short-code-counter";
    private static final String BASE62_ALPHABET = "0123456789abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ";

    private final StringRedisTemplate redisTemplate;

    public RedisShortCodeGenerator(StringRedisTemplate redisTemplate) {
        this.redisTemplate = redisTemplate;
    }

    @Override
    public String nextShortCode() {
        Long value = redisTemplate.opsForValue().increment(COUNTER_KEY);
        if (value == null) {
            throw new IllegalStateException("Unable to increment Redis counter");
        }
        return toBase62(value);
    }

    private String toBase62(long value) {
        if (value == 0) {
            return "0";
        }

        StringBuilder result = new StringBuilder();
        while (value > 0) {
            int index = (int) (value % BASE62_ALPHABET.length());
            result.append(BASE62_ALPHABET.charAt(index));
            value /= BASE62_ALPHABET.length();
        }
        return result.reverse().toString();
    }
}

package com.Project.BookingSystem.idempotency;

import com.Project.BookingSystem.booking.dto.BookingResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import java.time.Duration;


@Service
@RequiredArgsConstructor
public class IdempotencyServiceImp implements IdempotencyService {
    private static final String prefix="booking:";
    private final RedisTemplate<String, Object> redisTemplate;
    private static final Duration TTL= Duration.ofMinutes(10);

    @Override
    public BookingResponse get(String key) {
        String redisKey =prefix+key;
      return (BookingResponse) redisTemplate.opsForValue().get(redisKey);
    }
    @Override
    public void save(String key, BookingResponse bookingResponse) {
        String redisKey = prefix+key;
     redisTemplate.opsForValue().set(redisKey, bookingResponse,TTL);
    }


}

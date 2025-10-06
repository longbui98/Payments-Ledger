package com.payment.ledger.service.impl;

import com.payment.ledger.service.ICacheService;
import lombok.extern.slf4j.Slf4j;
import org.redisson.api.RBucket;
import org.redisson.api.RedissonClient;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.ZoneOffset;
import java.util.Date;
import java.util.Optional;

@Service
@Slf4j
public class CacheServiceImpl implements ICacheService {
    private final RedissonClient redisson;

    public CacheServiceImpl(RedissonClient redissonClient) {
        this.redisson = redissonClient;
    }
    @Override
    public void set(String key, Object value) {
        RBucket<Object> bucket = redisson.getBucket(key);
        var existedBefore = bucket.isExists();
        bucket.set(value);
        if (!existedBefore) {
            var endOfDay = endOfDayUtc();
            try {
                bucket.expireAt(Date.from(endOfDay));
            } catch (Exception e) {
                log.warn("Failed to set expireAt for key {}: {}", key, e.getMessage());
            }
        }
    }

    private static Instant endOfDayUtc() {
        LocalDate todayUtc = LocalDate.now(ZoneOffset.UTC);
        return todayUtc.atTime(LocalTime.of(23, 59, 59)).toInstant(ZoneOffset.UTC);
    }

    @Override
    public <V> Optional<V> get(String key) {
        RBucket<V> bucket = redisson.getBucket(key);
        return Optional.ofNullable(bucket.get());
    }
}

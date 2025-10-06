package com.payment.ledger.service;

import java.util.Optional;

public interface ICacheService {
    void set(String key, Object value);
    <V> Optional<V> get(String key);
}

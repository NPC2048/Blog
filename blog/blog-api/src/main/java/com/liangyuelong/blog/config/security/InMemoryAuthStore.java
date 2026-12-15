package com.liangyuelong.blog.config.security;

import org.springframework.stereotype.Component;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/**
 * 内存验证码/登录次数存储，替代旧的 Redis
 *
 * @author yuelong.liang
 */
@Component
public class InMemoryAuthStore {

    private record Entry(String value, long expireAt) {
    }

    private final ConcurrentMap<String, Entry> store = new ConcurrentHashMap<>();

    public void put(String key, String value, long ttlSeconds) {
        store.put(key, new Entry(value, System.currentTimeMillis() + ttlSeconds * 1000L));
    }

    public String get(String key) {
        Entry entry = store.get(key);
        if (entry == null) {
            return null;
        }
        if (entry.expireAt() < System.currentTimeMillis()) {
            store.remove(key, entry);
            return null;
        }
        return entry.value();
    }

    public void delete(String key) {
        store.remove(key);
    }

    /**
     * 计数 +1；首次写入或已过期时重置为 1
     */
    public int increment(String key, long ttlSeconds) {
        long now = System.currentTimeMillis();
        Entry updated = store.compute(key, (k, old) -> {
            if (old == null || old.expireAt() < now) {
                return new Entry("1", now + ttlSeconds * 1000L);
            }
            try {
                int value = Integer.parseInt(old.value()) + 1;
                return new Entry(String.valueOf(value), old.expireAt());
            } catch (NumberFormatException e) {
                return new Entry("1", now + ttlSeconds * 1000L);
            }
        });
        return Integer.parseInt(updated.value());
    }
}

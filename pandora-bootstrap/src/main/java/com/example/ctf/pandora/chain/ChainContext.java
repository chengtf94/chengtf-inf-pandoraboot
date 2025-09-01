package com.example.ctf.pandora.chain;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/**
 * @description: TODO
 * @author: 成腾飞
 * @date: 2025/8/30 23:10
 */
public class ChainContext {

    private Map<Key<?>, Object> map = new ConcurrentHashMap<>();

    public <T> void put(Key<T> key, T value) {
        map.put(key, value);
    }

    public <T> T get(Key<T> key) {
        return (T) map.get(key);
    }

}

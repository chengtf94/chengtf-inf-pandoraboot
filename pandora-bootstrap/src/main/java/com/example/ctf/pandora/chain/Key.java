package com.example.ctf.pandora.chain;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/**
 * @description: TODO
 * @author: 成腾飞
 * @date: 2025/8/30 23:12
 */
public class Key<T> {

    static ConcurrentMap<String, Key<?>> constants = new ConcurrentHashMap<>();

    public static <T> Key<T> valueOf(String name) {
        return (Key<T>) constants.computeIfAbsent(name, k -> new Key());
    }


}

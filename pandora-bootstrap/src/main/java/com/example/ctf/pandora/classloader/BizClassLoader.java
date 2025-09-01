package com.example.ctf.pandora.classloader;

import java.net.URL;
import java.util.Map;

/**
 * @description: TODO
 * @author: 成腾飞
 * @date: 2025/8/30 23:28
 */
public interface BizClassLoader {
    void setClassCache(Map<String, Class<?>> classCache);
    void setContainerClassLoader(ClassLoader containerClassLoader);
    void addURL(URL url);
}

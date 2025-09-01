package com.example.ctf.pandora.classloader;

import com.example.ctf.pandora.classloader.fast.FastURLClassLoader;

import java.net.URL;
import java.util.Map;

/**
 * @description: TODO
 * @author: 成腾飞
 * @date: 2025/8/30 23:32
 */
public class LaunchedURLClassLoader extends FastURLClassLoader implements BizClassLoader {

    public LaunchedURLClassLoader(URL[] urls, ClassLoader parent) {
        super(urls, parent);
    }

    @Override
    public void setClassCache(Map<String, Class<?>> classCache) {

    }

    @Override
    public void setContainerClassLoader(ClassLoader containerClassLoader) {

    }

    @Override
    public void addURL(URL url) {

    }
}

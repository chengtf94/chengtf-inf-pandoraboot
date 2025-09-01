package com.example.ctf.pandora.classloader.fast;

import java.io.Closeable;
import java.net.URL;
import java.net.URLClassLoader;

/**
 * @description: TODO
 * @author: 成腾飞
 * @date: 2025/8/30 23:32
 */
public class FastURLClassLoader extends URLClassLoader implements Closeable {

    private final static URL[] EMPTY_URL_ARRAY = new URL[0];

//    private final

    public FastURLClassLoader(URL[] urls, ClassLoader parent) {
        super(urls, parent);

    }

}

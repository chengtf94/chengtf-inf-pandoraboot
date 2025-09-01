package com.example.ctf.pandora.loader;

import java.net.URL;
import java.net.URLClassLoader;

/**
 * @description: TODO
 * @author: 成腾飞
 * @date: 2025/8/30 23:03
 */
public class ClassLoaderUtils {

    public static URL[] getUrls(ClassLoader classLoader) {
        if (classLoader instanceof URLClassLoader) {
            return ((URLClassLoader) classLoader).getURLs();
        }


        return null;
    }


}

package com.example.ctf.pandora.chain;

import com.example.ctf.pandora.classloader.BizClassLoader;

import java.net.URL;
import java.util.List;
import java.util.Map;

/**
 * @description: TODO
 * @author: 成腾飞
 * @date: 2025/8/30 23:20
 */
public class Keys {

    public static final Key<String[]> ARGS = Key.valueOf("args");
    public static final Key<String> MARK_CLASS = Key.valueOf("markSarLoadedClass");
    public static final Key<BizClassLoader> BIZ_CLASSLOADER = Key.valueOf("bizClassLoader");
    public static final Key<URL> SAR_LOCATION = Key.valueOf("sarLocation");
    public static final Key<URL> APP_LOCATION = Key.valueOf("appLocation");
    public static final Key<List<URL>> PLUGIN_URLS = Key.valueOf("pluginUrls");
    public static final Key<String> BOOT_CLASS = Key.valueOf("bootClass");
    public static final Key<String> MAIN_CLASS = Key.valueOf("mainClass");
    public static final Key<Map<String, Class<?>>> CACHE_CLASSES = Key.valueOf("cacheClasses");






}

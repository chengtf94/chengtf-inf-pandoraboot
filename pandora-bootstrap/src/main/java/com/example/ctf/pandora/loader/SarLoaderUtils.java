package com.example.ctf.pandora.loader;

import com.example.ctf.pandora.Constants;

import java.io.File;
import java.lang.reflect.Field;
import java.net.URL;
import java.net.URLClassLoader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import static com.example.ctf.pandora.Constants.PANDORA_LOCATION;

/**
 * @description: TODO
 * @author: 成腾飞
 * @date: 2025/8/30 23:48
 */
public class SarLoaderUtils {

    private final static String SAR_GUIDE_PROPERTIES = "com/taobao/pandora/guide.properties";

    public static URL findExternalSar() throws Exception {
        String pandoraLocation = System.getProperty(PANDORA_LOCATION);
        if (null == pandoraLocation) {
            return null;
        }
        File sar = new File(pandoraLocation);
        return sar.toURI().toURL();
    }

    public static URL findFromClassPath(URL[] urls) throws Exception {
        ClassLoader classLoader = new URLClassLoader(urls, ClassLoader.getSystemClassLoader().getParent());
        return findFromClassLoader(classLoader);
    }

    public static URL findFromClassLoader(ClassLoader classLoader) throws Exception {
        ArrayList<URL> resources = Collections.list(classLoader.getResources(SAR_GUIDE_PROPERTIES));
        if (resources.isEmpty()) {
            return null;
        }
        URL resource = resources.get(0);
        String resourceString = resource.toString();
        String pandoraLocationUrl = resourceString.substring(0, resourceString.length() - SAR_GUIDE_PROPERTIES.length());
        return new URL(pandoraLocationUrl);
    }

    public static URL findFromSystemClassLoader() throws Exception {
        URL[] urls = ClassLoaderUtils.getUrls(ClassLoader.getSystemClassLoader());
        return findFromClassPath(urls);
    }

    public static List<URL> findPluginsFromBizClassLoader(URL sar, ClassLoader bizClassLoader) throws Exception {
        return null;
    }

    public static void markSarLoaded(ClassLoader classLoader, String className, String fieldName, Object value) {
        if (null == className) {
            className = Constants.MARK_SRA_LOADED_CLASS;
        }
        try {
            Class<?> sarLaunchClass = classLoader.loadClass(className);
            Field declaredField = sarLaunchClass.getDeclaredField(fieldName);
            declaredField.setAccessible(true);
            declaredField.set(null, value);
        } catch (Throwable e) {
            // ignore
        }
    }
}

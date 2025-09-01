package com.example.ctf.pandora.chain.phase;

import com.example.ctf.pandora.chain.ChainContext;
import com.example.ctf.pandora.chain.Phase;
import com.example.ctf.pandora.classloader.BizClassLoader;

import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.net.URL;
import java.net.URLClassLoader;
import java.util.List;
import java.util.Map;

import static com.example.ctf.pandora.chain.Keys.*;

/**
 * @description: TODO
 * @author: 成腾飞
 * @date: 2025/8/31 00:04
 */
public class StartPandoraPhase implements Phase {

    private static final String LIB = "lib/";

    @Override
    public void handle(ChainContext chainContext) throws Exception {
        URL sarLocation = chainContext.get(SAR_LOCATION);
        BizClassLoader bizClassLoader = chainContext.get(BIZ_CLASSLOADER);
        List<URL> plugins = chainContext.get(PLUGIN_URLS);
        Map<String, Class<?>> cacheClasses = startPandora(sarLocation, plugins, bizClassLoader);
        chainContext.put(CACHE_CLASSES, cacheClasses);
    }

    private Map<String, Class<?>> startPandora(URL sarLocation, List<URL> plugins, BizClassLoader bizClassLoader) throws Exception {

        URL[] urls = new URL[plugins.size()];

        URLClassLoader pandoraContainerClassLoader = new URLClassLoader(urls,
                ClassLoader.getSystemClassLoader().getParent());

        Map<String, Class<?>> cacheClasses = startSarFromPandoraContainer(pandoraContainerClassLoader, plugins, (ClassLoader) bizClassLoader, sarLocation);
        bizClassLoader.setClassCache(cacheClasses);
        bizClassLoader.setContainerClassLoader(pandoraContainerClassLoader);
        return cacheClasses;

    }

    private Map<String, Class<?>> startSarFromPandoraContainer(URLClassLoader pandoraContainerClassLoader,
                                                               List<URL> pluginJarUrls,
                                                               ClassLoader bizClassLoader,
                                                               URL sarUrl) throws Exception{
        URL[] pluginUrls = pluginJarUrls.toArray(new URL[0]);
        Class<?> pandora = pandoraContainerClassLoader.loadClass("com.example.ctf.pandora.PandoraContainer");
        Thread.currentThread().setContextClassLoader(pandora.getClassLoader());
        Constructor<?> constructor = pandora.getConstructor(URL.class, URL[].class, ClassLoader.class);
        Object instance = constructor.newInstance(sarUrl, pluginUrls, bizClassLoader);
        invokeStart(instance);
        return invokeGetExportedClass(instance);
    }

    private Map<String, Class<?>> invokeGetExportedClass(Object pandoraContainer) throws Exception {
        Method cache = pandoraContainer.getClass().getDeclaredMethod("getExportedClass");
        return (Map<String, Class<?>> ) cache.invoke(pandoraContainer);
    }

    private void invokeStart(Object pandoraContainer) throws Exception {
        Method start = pandoraContainer.getClass().getDeclaredMethod("start");
        start.invoke(pandoraContainer);
    }


}

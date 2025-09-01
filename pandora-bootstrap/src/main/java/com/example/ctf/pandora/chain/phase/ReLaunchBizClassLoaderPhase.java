package com.example.ctf.pandora.chain.phase;

import com.example.ctf.pandora.chain.ChainContext;
import com.example.ctf.pandora.chain.Keys;
import com.example.ctf.pandora.chain.Phase;
import com.example.ctf.pandora.classloader.FilterLaunchedURLClassLoader;
import com.example.ctf.pandora.loader.ClassLoaderUtils;

import java.net.URL;

/**
 * @description: TODO
 * @author: 成腾飞
 * @date: 2025/8/30 23:19
 */
public class ReLaunchBizClassLoaderPhase implements Phase {

    private URL[] urls;

    public ReLaunchBizClassLoaderPhase() {
    }

    public ReLaunchBizClassLoaderPhase(URL[] urls) {
        if (null != urls) {
            this.urls = urls;
        }
    }

    @Override
    public void handle(ChainContext chainContext) {
        URL[] urls = this.urls;
        if (null == urls) {
            urls = ClassLoaderUtils.getUrls(this.getClass().getClassLoader());
            if (null == urls) {
                return;
            }
        }
        FilterLaunchedURLClassLoader filterLaunchedURLClassLoader = new FilterLaunchedURLClassLoader(urls, ClassLoader.getSystemClassLoader().getParent());
        chainContext.put(Keys.BIZ_CLASSLOADER, filterLaunchedURLClassLoader);
    }

}

package com.example.ctf.pandora.chain.phase;

import com.example.ctf.pandora.chain.ChainContext;
import com.example.ctf.pandora.chain.Phase;
import com.example.ctf.pandora.loader.SarLoaderUtils;

import java.net.URL;
import java.util.List;

import static com.example.ctf.pandora.chain.Keys.*;

/**
 * @description: TODO
 * @author: 成腾飞
 * @date: 2025/8/30 23:58
 */
public class PluginFromClassLoaderPhase implements Phase {

    private ClassLoader classLoader;

    public PluginFromClassLoaderPhase() {}

    public PluginFromClassLoaderPhase(ClassLoader classLoader) {
        super();
        this.classLoader = classLoader;
    }

    @Override
    public void handle(ChainContext chainContext) throws Exception {
        URL sarLocation = chainContext.get(SAR_LOCATION);
        if (null == classLoader) {
            classLoader = (ClassLoader) chainContext.get(BIZ_CLASSLOADER);
        }
        List<URL> pluginsFromBizClassLoader = SarLoaderUtils.findPluginsFromBizClassLoader(sarLocation, classLoader);
        chainContext.put(PLUGIN_URLS, pluginsFromBizClassLoader);
    }

}

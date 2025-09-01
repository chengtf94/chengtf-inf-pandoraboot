package com.example.ctf.pandora.chain.phase;

import com.example.ctf.pandora.chain.ChainContext;
import com.example.ctf.pandora.chain.Phase;
import com.example.ctf.pandora.classloader.BizClassLoader;
import com.example.ctf.pandora.loader.ClassLoaderUtils;
import com.example.ctf.pandora.loader.SarLoaderUtils;

import java.net.URL;

import static com.example.ctf.pandora.chain.Keys.*;

/**
 * @description: 重要！！！
 * @author: 成腾飞
 * @date: 2025/8/30 23:41
 */
public class SarLocationPhase implements Phase {

    private URL location;

    public SarLocationPhase() {}

    public SarLocationPhase(URL location) {
        super();
        this.location = location;
    }

    @Override
    public void handle(ChainContext chainContext)  throws Exception {
        if (null != location) {
            chainContext.put(SAR_LOCATION, location);
            return;
        }
        URL appLocation = chainContext.get(APP_LOCATION);
        BizClassLoader bizClassLoader = chainContext.get(BIZ_CLASSLOADER);
        URL sar = findSar(ClassLoaderUtils.getUrls((ClassLoader) bizClassLoader));
        chainContext.put(SAR_LOCATION, sar);
    }

    private URL findSar(URL[] urls) throws  Exception {
        URL sar = SarLoaderUtils.findExternalSar();
        if (null == sar) {
            sar = SarLoaderUtils.findFromClassPath(urls);
        }
        if (null == sar) {
            sar = SarLoaderUtils.findFromSystemClassLoader();
        }
        return sar;
    }

    public URL getLocation() {
        return location;
    }

    public void setLocation(URL location) {
        this.location = location;
    }
}

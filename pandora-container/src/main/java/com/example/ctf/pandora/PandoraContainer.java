package com.example.ctf.pandora;

import com.example.ctf.pandora.api.container.Container;
import com.example.ctf.pandora.api.container.ServiceRegister;

import java.util.Collections;
import java.util.Map;

/**
 * @description: Pandora容器
 * @author: 成腾飞
 * @date: 2025/8/31 00:27
 */
public class PandoraContainer implements Container {
    @Override
    public void start() throws Exception {

    }

    @Override
    public void stop() throws Exception {

    }

    @Override
    public Map<String, Class<?>> getExportedClasses() {
        return Collections.emptyMap();
    }

    @Override
    public ServiceRegister serviceRegister() {
        return null;
    }
}

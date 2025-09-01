package com.example.ctf.pandora.api.container;

import java.util.Map;

/**
 * @description: Pandora容器接口
 * @author: 成腾飞
 * @date: 2025/8/31 00:52
 */
public interface Container {

    void start() throws Exception;
    void stop() throws Exception;
    Map<String, Class<?>> getExportedClasses();
    ServiceRegister serviceRegister();

}

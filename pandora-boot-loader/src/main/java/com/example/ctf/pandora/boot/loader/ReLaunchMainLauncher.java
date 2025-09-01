package com.example.ctf.pandora.boot.loader;

import com.example.ctf.pandora.client.PandoraClient;
import com.example.ctf.pandora.client.ReLaunchPandoraClientBuilder;
import com.example.ctf.pandora.loader.ClassLoaderUtils;

import java.net.URL;

/**
 * @description: ReLaunchMainLauncher
 * @author: 成腾飞
 * @date: 2025/8/30 22:46
 */
public class ReLaunchMainLauncher {

    public static void launch(String[] args, boolean excludeSdkJars) throws Exception {
        PandoraClient pandoraClient = new ReLaunchPandoraClientBuilder()
                .with(builder -> {
                    builder.args = args;
                    builder.urls = buildUrls(excludeSdkJars);
                })
                .createPandoraClient();
        pandoraClient.start();
    }


    private static URL[] buildUrls(boolean excludeSdkJars) {
        return ClassLoaderUtils.getUrls(ReLaunchMainLauncher.class.getClassLoader());
    }
}

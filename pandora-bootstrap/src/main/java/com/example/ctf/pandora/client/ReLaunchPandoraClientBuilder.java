package com.example.ctf.pandora.client;

import com.example.ctf.pandora.chain.phase.*;

import java.net.URL;
import java.util.function.Consumer;

/**
 * @description: TODO
 * @author: 成腾飞
 * @date: 2025/8/30 22:54
 */
public class ReLaunchPandoraClientBuilder {

    public String[] args;

    public URL[] urls;

    public String markSarLoadedClass;

    public ClassLoader findPluginClassLoader;

    public ReLaunchPandoraClientBuilder with(Consumer<ReLaunchPandoraClientBuilder> builderConsumer) {
        builderConsumer.accept(this);
        return this;
    }

    public PandoraClient createPandoraClient() {
        PandoraClient pandoraClient = new PandoraClient();

        pandoraClient.addPhase(new ArgsPhase(args));
        pandoraClient.addPhase(new MarkSarLoadedClassPhase(markSarLoadedClass));
        pandoraClient.addPhase(new ReLaunchBizClassLoaderPhase(urls));

        // 寻找sar包、插件包
        pandoraClient.addPhase(new SarLocationPhase());
        pandoraClient.addPhase(new PluginFromClassLoaderPhase(findPluginClassLoader));

        // 启动Pandora
        pandoraClient.addPhase(new StartPandoraPhase());

        // 添加应用主类
        pandoraClient.addPhase(new StackMainClassPhase());

        // 启动业务应用
        pandoraClient.addPhase(new StartAppPhase());

        pandoraClient.addPhase(new SuspendPhase());

        return new PandoraClient();
    }

}

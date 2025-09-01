package com.example.ctf.pandora.chain.phase;

import com.example.ctf.pandora.chain.ChainContext;
import com.example.ctf.pandora.chain.Phase;
import com.example.ctf.pandora.loader.SarLoaderUtils;

import static com.example.ctf.pandora.chain.Keys.*;

/**
 * @description: 根据已有的bizClassLoader 和 mainClass启动应用
 * @author: 成腾飞
 * @date: 2025/8/31 00:33
 */
public class StartAppPhase implements Phase {

    @Override
    public void handle(ChainContext chainContext) throws Exception {
        ClassLoader bizClassLoader = (ClassLoader) chainContext.get(BIZ_CLASSLOADER);
        String className = chainContext.get(MARK_CLASS);
        SarLoaderUtils.markSarLoaded(bizClassLoader, className, "sarLoaded", true);
        Thread.currentThread().setContextClassLoader(bizClassLoader);
        new MainMethodRunner(chainContext.get(MAIN_CLASS), chainContext.get(ARGS));
    }

    static class MainMethodRunner{
        private final String mainClassName;
        private final String[] args;

        public MainMethodRunner(String mainClassName, String[] args) {
            this.mainClassName = mainClassName;
            this.args = null != args ? args.clone() : new String[0];
        }

        public void run() throws Exception {
            ClassLoader classLoader = Thread.currentThread().getContextClassLoader();
            Class<?> mainClass = classLoader.loadClass(mainClassName);
            mainClass.getDeclaredMethod("main", String[].class).invoke(null, (Object) args);
        }

    }


}

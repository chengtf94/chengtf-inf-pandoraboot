package com.example.ctf.pandora.chain.phase;

import com.example.ctf.pandora.chain.ChainContext;
import com.example.ctf.pandora.chain.Phase;

import static com.example.ctf.pandora.chain.Keys.MAIN_CLASS;


/**
 * @description: TODO
 * @author: 成腾飞
 * @date: 2025/8/30 23:19
 */
public class StackMainClassPhase implements Phase {

    @Override
    public void handle(ChainContext chainContext) {
        try {
            StackTraceElement[] stackTrace = new RuntimeException().getStackTrace();
            for (StackTraceElement stackTraceElement : stackTrace) {
                if ("main".equals(stackTraceElement.getMethodName())) {
                    Class<?> mainApplicationClass = Class.forName(stackTraceElement.getClassName());
                    chainContext.put(MAIN_CLASS, mainApplicationClass.getName());
                    return;
                }
            }
        } catch (ClassNotFoundException ex) {
            // ignore
        }
    }

}

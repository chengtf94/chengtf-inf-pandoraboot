package com.example.ctf.pandora.boot;

import com.example.ctf.pandora.boot.loader.ReLaunchMainLauncher;

/**
 * @description: PandoraApplication
 * @author: 成腾飞
 * @date: 2025/8/30 22:43
 */
public class PandoraApplication {

    public PandoraApplication run(String[] args) {
        try{
            ReLaunchMainLauncher.launch(args, false);
        } catch (Throwable t) {
            throw new RuntimeException("failed to launch pandora application", t);
        }
        return this;
    }

}

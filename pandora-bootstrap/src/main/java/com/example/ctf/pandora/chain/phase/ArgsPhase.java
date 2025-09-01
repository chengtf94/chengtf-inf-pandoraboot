package com.example.ctf.pandora.chain.phase;

import com.example.ctf.pandora.chain.ChainContext;
import com.example.ctf.pandora.chain.Keys;
import com.example.ctf.pandora.chain.Phase;

/**
 * @description: TODO
 * @author: 成腾飞
 * @date: 2025/8/30 23:19
 */
public class ArgsPhase implements Phase {

    private String[] args = new String[0];

    public ArgsPhase() {
    }

    public ArgsPhase(String[] args) {
        if (null != args) {
            this.args = args;
        }
    }

    @Override
    public void handle(ChainContext chainContext) {
        chainContext.put(Keys.ARGS, args);
    }

}

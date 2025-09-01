package com.example.ctf.pandora.chain.phase.defaults;

import com.example.ctf.pandora.chain.ChainContext;
import com.example.ctf.pandora.chain.Phase;

/**
 * @description: TODO
 * @author: 成腾飞
 * @date: 2025/8/31 00:44
 */
public class FirstPhase implements Phase {

    public final static FirstPhase INSTANCE = new FirstPhase();

    @Override
    public void handle(ChainContext chainContext) throws Exception {

    }

    @Override
    public int order() {
        return Integer.MIN_VALUE;
    }
}

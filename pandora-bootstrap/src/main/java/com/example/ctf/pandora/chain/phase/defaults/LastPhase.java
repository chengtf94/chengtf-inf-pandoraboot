package com.example.ctf.pandora.chain.phase.defaults;

import com.example.ctf.pandora.chain.ChainContext;
import com.example.ctf.pandora.chain.Phase;

/**
 * @description: TODO
 * @author: 成腾飞
 * @date: 2025/8/31 00:44
 */
public class LastPhase implements Phase {

    public final static LastPhase INSTANCE = new LastPhase();

    @Override
    public void handle(ChainContext chainContext) throws Exception {

    }

    @Override
    public int order() {
        return Integer.MAX_VALUE;
    }
}

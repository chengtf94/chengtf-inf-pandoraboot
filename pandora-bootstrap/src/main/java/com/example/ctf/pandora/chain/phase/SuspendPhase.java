package com.example.ctf.pandora.chain.phase;

import com.example.ctf.pandora.chain.ChainContext;
import com.example.ctf.pandora.chain.Phase;

/**
 * @description: TODO
 * @author: 成腾飞
 * @date: 2025/8/31 00:42
 */
public class SuspendPhase implements Phase {

    @Override
    public void handle(ChainContext chainContext) throws Exception {
        Thread.sleep(Long.MAX_VALUE);
    }

}

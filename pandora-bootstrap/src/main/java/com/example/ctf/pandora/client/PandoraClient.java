package com.example.ctf.pandora.client;

import com.example.ctf.pandora.chain.Chain;
import com.example.ctf.pandora.chain.ChainContext;
import com.example.ctf.pandora.chain.DefaultChain;
import com.example.ctf.pandora.chain.Phase;

/**
 * @description: TODO
 * @author: 成腾飞
 * @date: 2025/8/30 22:56
 */
public class PandoraClient {

    private ChainContext chainContext = new ChainContext();
    private Chain chain = new DefaultChain();

    public PandoraClient addPhase(Phase phase) {
        chain.addPhase(phase);
        return this;
    }

    public void start() throws Exception {
        chain.execute(chainContext);
    }

}

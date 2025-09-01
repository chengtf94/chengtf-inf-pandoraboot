package com.example.ctf.pandora.chain;

/**
 * @description: TODO
 * @author: 成腾飞
 * @date: 2025/8/30 23:16
 */
public interface Chain {

    boolean addPhase(Phase phase);
    boolean removePhase(Phase phase);
    void execute(ChainContext chainContext) throws Exception;
    Phase currentPhase();
    boolean finished();
}

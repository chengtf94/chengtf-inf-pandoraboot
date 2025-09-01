package com.example.ctf.pandora.chain;

/**
 * @description: TODO
 * @author: 成腾飞
 * @date: 2025/8/30 23:09
 */
public interface Phase {

    int DEFAULT_ORDER = 50;

    void handle(ChainContext chainContext) throws Exception;

    default int order() {
      return DEFAULT_ORDER;
    }

}

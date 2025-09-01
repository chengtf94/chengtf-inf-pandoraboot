package com.example.ctf.pandora.chain.phase;

import com.example.ctf.pandora.Constants;
import com.example.ctf.pandora.chain.ChainContext;
import com.example.ctf.pandora.chain.Keys;
import com.example.ctf.pandora.chain.Phase;

/**
 * @description: TODO
 * @author: 成腾飞
 * @date: 2025/8/30 23:19
 */
public class MarkSarLoadedClassPhase implements Phase {

    private String markClass = Constants.MARK_SRA_LOADED_CLASS;

    public MarkSarLoadedClassPhase() {
    }

    public MarkSarLoadedClassPhase(String markClass) {
        if (null != markClass) {
            this.markClass = markClass;
        }
    }

    @Override
    public void handle(ChainContext chainContext) {
        chainContext.put(Keys.MARK_CLASS, markClass);
    }

}

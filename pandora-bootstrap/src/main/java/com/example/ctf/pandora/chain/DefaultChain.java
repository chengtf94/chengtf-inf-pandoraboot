package com.example.ctf.pandora.chain;

import com.example.ctf.pandora.chain.phase.defaults.FirstPhase;
import com.example.ctf.pandora.chain.phase.defaults.LastPhase;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

/**
 * @description: TODO
 * @author: 成腾飞
 * @date: 2025/8/30 23:17
 */
public class DefaultChain implements Chain {

    private List<Phase> phases = new ArrayList<>();

    private Phase currentPhase;

    public DefaultChain() {
        addPhase(FirstPhase.INSTANCE);
        addPhase(LastPhase.INSTANCE);
        this.currentPhase = FirstPhase.INSTANCE;
    }

    @Override
    public boolean addPhase(Phase phase) {
        boolean add = phases.add(phase);
        phases.sort(Comparator.comparing(Phase::order));
        return add;
    }

    @Override
    public boolean removePhase(Phase phase) {
        return phases.remove(phase);
    }

    @Override
    public void execute(ChainContext chainContext) throws Exception {
        while (!finished()) {
            Phase next = next();
            next.handle(chainContext);
        }
    }

    private Phase next() {
        if ((currentPhase instanceof LastPhase)) {
            return currentPhase;
        }
        int index = phases.indexOf(currentPhase);
        currentPhase = phases.get(index + 1);
        return currentPhase;
    }

    @Override
    public Phase currentPhase() {
        return currentPhase;
    }

    @Override
    public boolean finished() {
        return currentPhase instanceof LastPhase;
    }
}

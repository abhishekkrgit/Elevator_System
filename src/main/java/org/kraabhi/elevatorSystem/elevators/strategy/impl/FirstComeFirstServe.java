package org.kraabhi.elevatorSystem.elevators.strategy.impl;

import org.kraabhi.elevatorSystem.elevators.model.ElevatorState;
import org.kraabhi.elevatorSystem.elevators.strategy.ElevatorControlStrategy;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;

public class FirstComeFirstServe implements ElevatorControlStrategy {
    @Override
    public List<Integer> planRoute(ElevatorState state,
                                   List<Integer> pending,
                                   int minFloor,
                                   int maxFloor) {

        // Keep original arrival order but dedupe floors to avoid re-stopping
        LinkedHashSet<Integer> orderedUnique = new LinkedHashSet<>();
        int curr = state.getCurrFloor();

        for (Integer f : pending) {
            if (f == null) continue;
            if (f < minFloor || f > maxFloor) continue;
            if (f == curr) continue; // already here; no movement needed
            orderedUnique.add(f);
        }

        return new ArrayList<>(orderedUnique); // FCFS order preserved
    }

}

package org.kraabhi.elevatorSystem.elevators.strategy;

import org.kraabhi.elevatorSystem.elevators.model.ElevatorState;

import java.util.List;

public interface ElevatorControlStrategy {
    List<Integer> planRoute(ElevatorState state,
                            List<Integer> pending,
                            int minFloor,
                            int maxFloor);
}

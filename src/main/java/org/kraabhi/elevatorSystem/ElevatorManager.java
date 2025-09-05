package org.kraabhi.elevatorSystem;

import org.kraabhi.elevatorSystem.elevators.Elevator;

import java.util.HashMap;
import java.util.Map;

public class ElevatorManager {
    private final Map<Integer, Elevator> elevators = new HashMap<>();
    private int elevatorCount;

    private ElevatorManager() {
        this.elevatorCount = 0;
    }

    private static class Holder {
        static final ElevatorManager INSTANCE = new ElevatorManager();
    }

    public static ElevatorManager getInstance() {
        return Holder.INSTANCE;
    }

    public synchronized void initializeElevators(int noOfElevator, int capacity, int minFloor, int maxFloor) {
        int start = elevatorCount;
        for (int i = start; i < start + noOfElevator; i++) {
            elevators.put(i, new Elevator(i, capacity, minFloor, maxFloor));
        }
        elevatorCount += noOfElevator;
    }

    public synchronized Elevator getElevator(int elevatorId) {
        return elevators.get(elevatorId);
    }

    public synchronized int getElevatorCount() {
        return elevatorCount;
    }
}

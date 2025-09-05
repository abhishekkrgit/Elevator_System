package org.kraabhi.elevatorSystem.elevators;

import org.kraabhi.elevatorSystem.elevators.strategy.ElevatorControlStrategy;
import org.kraabhi.elevatorSystem.elevators.strategy.impl.FirstComeFirstServe;

import java.util.List;

public class Elevator {
    private int elevatorId;
    private int capacity;
    private int minFloor;
    private int maxFloor;
    private ElevatorController controller;

    public  Elevator(int id, int capacity, int minFloor, int maxFloor){
        this.elevatorId = id;
        this.capacity = capacity;
        this.minFloor = minFloor;
        this.maxFloor = maxFloor;
        ElevatorControlStrategy strategy = new FirstComeFirstServe();
        this.controller = new ElevatorController(strategy, minFloor, maxFloor);

    }
    /** Keep this name to match your existing calls; returns the planned route. */

    public List<Integer> moveElevatorToFloor(int floor){
        return this.controller.moveElevatorToFloor(floor);
    }

}

package org.kraabhi.elevatorSystem.elevators;

import lombok.Data;
import org.kraabhi.elevatorSystem.Constants.DIRECTION;
import org.kraabhi.elevatorSystem.Constants.ELEVATOR_STATUS;
import org.kraabhi.elevatorSystem.elevators.model.ElevatorState;
import org.kraabhi.elevatorSystem.elevators.strategy.ElevatorControlStrategy;

import java.util.ArrayList;
import java.util.List;

@Data
public class ElevatorController {
    private ElevatorState elevatorState;
    private ElevatorControlStrategy controlStrategy;
    private int minFloor;
    private int maxFloor;
    private final List<Integer> pending = new ArrayList<>();


    public ElevatorController(ElevatorControlStrategy controlStrategy,
                              int minFloor,
                              int maxFloor){
        this.elevatorState = new ElevatorState();
        this.elevatorState.setStatus(ELEVATOR_STATUS.IDLE);
        this.elevatorState.setCurrFloor(minFloor); // consider starting at minFloor instead of 0 if min≠0
        this.elevatorState.setCurrDirn(DIRECTION.UP);
        this.controlStrategy = controlStrategy;
        this.maxFloor = maxFloor;
        this.minFloor = minFloor;
    }

    public List<Integer> moveElevatorToFloor(int floorNum) {
        if (floorNum < minFloor || floorNum > maxFloor) {
            throw new IllegalArgumentException("Floor out of range: " + floorNum);
        }

        if (!pending.contains(floorNum)) {
            pending.add(floorNum);
        }

        List<Integer> route = controlStrategy.planRoute(elevatorState, pending, minFloor, maxFloor);

        if (!route.isEmpty()) {
            elevatorState.setStatus(ELEVATOR_STATUS.MOVING);

            for (Integer target : route) {
                int curr = elevatorState.getCurrFloor();

                if (target > curr) {
                    elevatorState.setCurrDirn(DIRECTION.UP);
                    for (int f = curr + 1; f <= target; f++) {
                        elevatorState.setCurrFloor(f);
                        log("Moving UP → floor " + f);
                        sleep();
                    }
                } else if (target < curr) {
                    elevatorState.setCurrDirn(DIRECTION.DOWN);
                    for (int f = curr - 1; f >= target; f--) {
                        elevatorState.setCurrFloor(f);
                        log("Moving DOWN → floor " + f);
                        sleep();
                    }
                } else {
                    log("Already at requested floor " + curr);
                }

                log("Arrived at floor " + target + " (doors open)");
                sleep(); // simulate dwell time
            }
            elevatorState.setStatus(ELEVATOR_STATUS.IDLE);
        }

        pending.clear();
        return new ArrayList<>(route);
    }

    private void log(String msg) {
        System.out.printf("[Elevator] %s%n", msg);
    }

    private void sleep() {
        try {
            Thread.sleep(500); // half a second per floor (adjust as needed)
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}

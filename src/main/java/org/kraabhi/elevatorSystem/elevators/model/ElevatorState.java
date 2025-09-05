package org.kraabhi.elevatorSystem.elevators.model;

import lombok.Data;
import org.kraabhi.elevatorSystem.Constants.DIRECTION;
import org.kraabhi.elevatorSystem.Constants.ELEVATOR_STATUS;

@Data
public class ElevatorState {
    private int currFloor;
    private DIRECTION currDirn;
    private ELEVATOR_STATUS status;
}

package org.kraabhi.elevatorSystem.Processor;

import org.kraabhi.elevatorSystem.ElevatorManager;
import org.kraabhi.elevatorSystem.Model.InternalReq;
import org.kraabhi.elevatorSystem.elevators.Elevator;

public class InternalReqProcessor {
    private ElevatorManager elevatorManager;

    public  InternalReqProcessor(){
        this.elevatorManager = ElevatorManager.getInstance();
    }

    public void processReq(InternalReq request){
        Elevator elevator = this.elevatorManager.getElevator(request.getElevatorId());
        if (elevator == null) {
            throw new IllegalArgumentException("Invalid elevatorId: " + request.getElevatorId());
        }
        elevator.moveElevatorToFloor(request.getDestFloor());
    }
}

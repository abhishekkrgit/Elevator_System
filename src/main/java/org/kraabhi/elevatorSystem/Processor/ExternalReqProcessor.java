package org.kraabhi.elevatorSystem.Processor;

import org.kraabhi.elevatorSystem.ElevatorManager;
import org.kraabhi.elevatorSystem.Model.ExternalReq;
import org.kraabhi.elevatorSystem.elevators.Elevator;
import org.kraabhi.elevatorSystem.strategy.elevatorSelection.ElevatorSelectionStrategy;

public class ExternalReqProcessor {
    private ElevatorSelectionStrategy elevatorSelectionStrategy;
    private ElevatorManager elevatorManager;

    public ExternalReqProcessor(ElevatorSelectionStrategy elevatorSelectionStrategy){
        this.elevatorSelectionStrategy = elevatorSelectionStrategy;
        this.elevatorManager = ElevatorManager.getInstance();
    }

    public int processReq(ExternalReq externalReq) {
        int elevatorId = this.elevatorSelectionStrategy.getElevator(externalReq.getSrcFloor());
        Elevator elevator = elevatorManager.getElevator(elevatorId);
        if (elevator == null) {
            throw new IllegalArgumentException("Invalid elevatorId selected: " + elevatorId);
        }
        System.out.printf("External request at floor %d going %s assigned to elevator %d%n",
                externalReq.getSrcFloor(),
                externalReq.getDirection(),
                elevatorId);

        // 3. enqueue the external request (move elevator to source floor)
        elevator.moveElevatorToFloor(externalReq.getSrcFloor());


        return elevatorId;
    }
}

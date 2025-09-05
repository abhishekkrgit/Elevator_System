package org.kraabhi;

import org.kraabhi.elevatorSystem.Constants.DIRECTION;
import org.kraabhi.elevatorSystem.ElevatorSystem;
import org.kraabhi.elevatorSystem.Model.ExternalReq;
import org.kraabhi.elevatorSystem.Model.InternalReq;
import org.kraabhi.elevatorSystem.Processor.ExternalReqProcessor;
import org.kraabhi.elevatorSystem.Processor.InternalReqProcessor;
import org.kraabhi.elevatorSystem.elevators.Elevator;
import org.kraabhi.elevatorSystem.strategy.elevatorSelection.ElevatorSelectionStrategy;
import org.kraabhi.elevatorSystem.strategy.elevatorSelection.impl.OddEven;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        ElevatorSelectionStrategy strategy = new OddEven();
        ExternalReqProcessor externalProcessor = new ExternalReqProcessor(strategy);
        InternalReqProcessor internalProcessor = new InternalReqProcessor();
        ElevatorSystem system = ElevatorSystem.getInstance(
                2, 10,10, externalProcessor, internalProcessor);

        int elevatorId = system.sendExternalRequest(new ExternalReq(3, DIRECTION.UP));
        system.sendInternalRequest(new InternalReq(elevatorId, 7));

        elevatorId = system.sendExternalRequest(new ExternalReq(9, DIRECTION.DOWN));
        system.sendInternalRequest(new InternalReq(elevatorId, 4));

        elevatorId = system.sendExternalRequest(new ExternalReq(10, DIRECTION.DOWN));
        system.sendInternalRequest(new InternalReq(elevatorId, 8));
    }
}
package org.kraabhi.elevatorSystem;

import org.kraabhi.elevatorSystem.Model.ExternalReq;
import org.kraabhi.elevatorSystem.Model.InternalReq;
import org.kraabhi.elevatorSystem.Processor.ExternalReqProcessor;
import org.kraabhi.elevatorSystem.Processor.InternalReqProcessor;

public class ElevatorSystem {
    private static ElevatorSystem instance;
    private int noOfFloor;
    private int noOfElevator;
    private int capacity;
    private ExternalReqProcessor externalReqProcessor;
    private InternalReqProcessor internalReqProcessor;
    private ElevatorManager elevatorManager;

    private ElevatorSystem(int noOfFloor,
                           int noOfElevator,
                           int capacity,
                           ExternalReqProcessor externalReqProcessor,
                           InternalReqProcessor internalReqProcessor) {
        this.noOfElevator = noOfElevator;
        this.noOfFloor = noOfFloor;
        this.capacity = capacity; // <-- assign it
        this.externalReqProcessor = externalReqProcessor;
        this.internalReqProcessor = internalReqProcessor;
        this.elevatorManager = ElevatorManager.getInstance();
        elevatorManager.initializeElevators(noOfElevator, capacity, 0, noOfFloor);
    }

    public static ElevatorSystem getInstance(int noOfElevator,
                                             int noOfFloor,
                                             int capacity,
                                             ExternalReqProcessor externalReqProcessor,
                                             InternalReqProcessor internalReqProcessor) {
        if (instance == null) {
            synchronized (ElevatorSystem.class) {
                if (instance == null) {
                    instance = new ElevatorSystem(noOfFloor, noOfElevator, capacity, externalReqProcessor, internalReqProcessor);
                }
            }
        }
        return instance;
    }

    public int sendExternalRequest(ExternalReq externalReq) {
        return this.externalReqProcessor.processReq(externalReq);
    }

    public void sendInternalRequest(InternalReq internalReq) {
        this.internalReqProcessor.processReq(internalReq);
    }
}

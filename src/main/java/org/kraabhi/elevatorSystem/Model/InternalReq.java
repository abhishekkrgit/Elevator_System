package org.kraabhi.elevatorSystem.Model;

import lombok.Data;

@Data
public class InternalReq {
    private int elevatorId;
    private int destFloor;
    public InternalReq(int elevatorId, int destFloor){
        this.destFloor = destFloor;
        this.elevatorId = elevatorId;
    }
}

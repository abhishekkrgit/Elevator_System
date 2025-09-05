package org.kraabhi.elevatorSystem.Model;

import lombok.Data;
import org.kraabhi.elevatorSystem.Constants.DIRECTION;

@Data
public class ExternalReq {
    private int srcFloor;
    private DIRECTION direction;
    public ExternalReq(int srcFloor, DIRECTION direction){
        this.direction = direction;
        this.srcFloor = srcFloor;
    }

}

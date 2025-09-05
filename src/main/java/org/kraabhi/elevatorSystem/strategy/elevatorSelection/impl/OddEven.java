package org.kraabhi.elevatorSystem.strategy.elevatorSelection.impl;

import org.kraabhi.elevatorSystem.strategy.elevatorSelection.ElevatorSelectionStrategy;

public class OddEven implements ElevatorSelectionStrategy {
    @Override
    public  int getElevator(int floor){
        if(floor % 2 == 0){
            return 0;
        } else return 1;
    }
}

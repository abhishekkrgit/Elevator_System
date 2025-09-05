```mermaid

classDiagram
direction LR

class ElevatorSystem {
- static volatile ElevatorSystem instance
- int noOfFloor
- int noOfElevator
- int capacity
- ExternalReqProcessor externalReqProcessor
- InternalReqProcessor internalReqProcessor
- ElevatorManager elevatorManager
+ getInstance(noOfElevator:int, noOfFloor:int, capacity:int, ext:ExternalReqProcessor, in:InternalReqProcessor) ElevatorSystem
+ sendExternalRequest(req: ExternalReq) int
+ sendInternalRequest(req: InternalReq) void
  }

class ElevatorManager {
- Map~Integer, Elevator~ elevators
- int elevatorCount
+ getInstance() ElevatorManager
+ initializeElevators(no:int, capacity:int, min:int, max:int) void
+ getElevator(id:int) Elevator
+ getElevatorCount() int
  }

class Elevator {
- int elevatorId
- int capacity
- int minFloor
- int maxFloor
- ElevatorController controller
+ moveElevatorToFloor(floor:int) List~Integer~
  }

class ElevatorController {
- ElevatorState elevatorState
- ElevatorControlStrategy controlStrategy
- int minFloor
- int maxFloor
- List~Integer~ pending
+ moveElevatorToFloor(floor:int) List~Integer~
  }

class ElevatorState {
+ int currFloor
+ DIRECTION currDirn
+ ELEVATOR_STATUS status
  }

class ExternalReqProcessor {
- ElevatorSelectionStrategy elevatorSelectionStrategy
- ElevatorManager elevatorManager
+ processReq(req: ExternalReq) int
  }

class InternalReqProcessor {
- ElevatorManager elevatorManager
+ processReq(req: InternalReq) void
  }

class ElevatorSelectionStrategy {
<<interface>>
+ getElevator(floor:int, elevatorCount:int) int
  }

class OddEven {
+ getElevator(floor:int, elevatorCount:int) int
  }

class ElevatorControlStrategy {
<<interface>>
+ planRoute(state:ElevatorState, pending:List~Integer~, min:int, max:int) List~Integer~
  }

class FirstComeFirstServe {
+ planRoute(...) List~Integer~
  }

class ExternalReq {
+ int srcFloor
+ DIRECTION direction
  }

class InternalReq {
+ int elevatorId
+ int destFloor
  }

class DIRECTION {
<<enum>>
UP
DOWN
}

class ELEVATOR_STATUS {
<<enum>>
IDLE
MOVING
NOT_WORKING
}

ElevatorSystem --> ElevatorManager
ElevatorSystem --> ExternalReqProcessor
ElevatorSystem --> InternalReqProcessor
ElevatorManager "1" --> "0..*" Elevator
Elevator --> ElevatorController
ElevatorController --> ElevatorState
ExternalReqProcessor --> ElevatorSelectionStrategy
ExternalReqProcessor --> ElevatorManager
InternalReqProcessor --> ElevatorManager
OddEven ..|> ElevatorSelectionStrategy
FirstComeFirstServe ..|> ElevatorControlStrategy
ElevatorController --> ElevatorControlStrategy
ExternalReqProcessor --> ExternalReq
InternalReqProcessor --> InternalReq
ElevatorState --> DIRECTION
ElevatorState --> ELEVATOR_STATUS

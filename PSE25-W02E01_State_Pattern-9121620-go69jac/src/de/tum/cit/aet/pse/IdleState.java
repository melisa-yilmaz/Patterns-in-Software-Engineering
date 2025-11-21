package de.tum.cit.aet.pse;

public class IdleState extends ElevatorState {
    
    public void request(int floor, Controller controller) {
        //System.out.println("IdleState: request for floor " + floor);

        if (floor != controller.getCurrentFloor()) {
            controller.setState(new MovingState());
        }
    }

    public void signal(int floor, Controller controller) { 
        //System.out.println("IdleState: signal for floor " + floor);
     }

    public String getName() { 
        return "Idle";
    }
}

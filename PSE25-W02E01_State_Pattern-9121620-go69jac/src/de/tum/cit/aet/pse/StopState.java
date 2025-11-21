package de.tum.cit.aet.pse;

public class StopState extends ElevatorState {
    	// this means that a new floor was requested (a user pressed the elevator button)
	public void request(int floor, Controller controller) {
        //System.out.println("StopState: request received for floor " + floor);

    }

	// this means the elevator reached a new floor that was requested
	public void signal(int floor, Controller controller) {
        //System.out.println("StopState: signaled received for floor " + floor);
        controller.getPool().remove(0);
    
        if (controller.getPool().isEmpty()) {
            controller.setState(new IdleState());
        } else {
            controller.setState(new MovingState());
        }
    }

	// this returns the name of the current state (e.g. 'idle')
	public String getName() {
        return "Stop";
    }
}

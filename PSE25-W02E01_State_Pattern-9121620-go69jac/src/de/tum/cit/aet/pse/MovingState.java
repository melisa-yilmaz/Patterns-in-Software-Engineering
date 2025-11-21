package de.tum.cit.aet.pse;

public class MovingState extends ElevatorState {

	public void request(int floor, Controller controller) {

        if (!controller.getPool().contains(floor)) {
            controller.getPool().add(floor);
            //System.out.println("MovingState added the floor " + floor);
            //Collections.sort(controller.getPool());
        }

    }

	// this means the elevator reached a new floor that was requested
	public void signal(int floor, Controller controller) {
        //System.out.println("MovingState: signaled the floor " + floor);

        if (floor == controller.getNextStop()) {
            controller.setState(new StopState());
        }

    }

	// this returns the name of the current state (e.g. 'idle')
	public String getName() {
        return "Moving";
    }
}

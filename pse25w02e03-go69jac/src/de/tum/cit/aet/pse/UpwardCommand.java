package de.tum.cit.aet.pse;

public class UpwardCommand implements Command {
    private float upwardSpeed;                     // The speed we want the drone to go
	private Drone drone;        // The reference to the drones motorController

	public UpwardCommand(float upwardSpeed, Drone drone) {
		this.upwardSpeed = upwardSpeed;
		this.drone = drone;
	}

	public void execute() {
		if (!drone.isFlying()) {
            drone.setFlying(true);
		}
        drone.flyUpward(upwardSpeed);
	}
}

package de.tum.cit.aet.pse;


/**
 * The pilot uses the RemoteControl to fly the drone. His/ Her role is the client in the Command Pattern
 **/
public class Pilot {

	private Drone drone = new Drone();     // Creating the drone
	private Camera camera = new Camera();  // Creating the camera
	private RemoteControl remoteControl = new RemoteControl();

	public static void main(String[] args) {
		new Pilot().droneFlight();
	}

	/**
	 * This function lets the drone fly up, fly forward, take a picture and return home
	 * To accomplish this a remote has to be created and the correct commands have to be given
	 * to the remotes controlDrone(...) function
	 */
	public void droneFlight() {

		/** TODO: 1. Add the correct commands and calls to perform the required flight maneuvers **/

		Command forwardCommand = new ForwardCommand(0, drone);
		Command upwarCommand = new UpwardCommand(0, drone);
		Command returnHomeCommand = new ReturnHomeCommand(drone);
		Command capturePhotoCommand = new CapturePhotoCommand(camera);

		remoteControl.controlDrone(upwarCommand);
		remoteControl.controlDrone(forwardCommand);
		remoteControl.controlDrone(capturePhotoCommand);
		remoteControl.controlDrone(returnHomeCommand);
		



	}

	public Drone getDrone() {
		return drone;
	}

	public void setDrone(Drone drone) {
		this.drone = drone;
	}

	public Camera getCamera() {
		return camera;
	}

	public void setCamera(Camera camera) {
		this.camera = camera;
	}

	public RemoteControl getRemoteControl() {
		return remoteControl;
	}

	public void setRemoteControl(RemoteControl remoteControl) {
		this.remoteControl = remoteControl;
	}
}

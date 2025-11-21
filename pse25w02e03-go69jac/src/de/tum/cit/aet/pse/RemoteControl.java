package de.tum.cit.aet.pse;

import java.util.ArrayList;
import java.util.List;

/**
 * This class represents the RemoteControl used to control the drone with.
 * It keeps a history with the previously sent commands and functions to control the drone with
 */
public class RemoteControl {
	private final List<Command> history; /** TODO: Uncomment me and add getter after the interface implementation **/

	/** TODO: Uncomment me after the interface implementation **/
    public RemoteControl() {
        history = new ArrayList<>();
    }

	public List<Command> getHistory() {
		return history;
	}

	/** TODO:  Add a controlDrone() function, taking a command, adding it to the command history and then executing it
	 /** Tells the drone to execute the given command **/

	public void controlDrone(Command command) {
		history.add(command);
		command.execute();
	}

}

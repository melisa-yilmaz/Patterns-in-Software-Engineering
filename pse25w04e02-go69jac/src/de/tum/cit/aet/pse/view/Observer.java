package de.tum.cit.aet.pse.view;

import de.tum.cit.aet.pse.model.Machine;

/**
 * This is an interface in order to implement the observer pattern.
 */
public interface Observer {

	void update(Machine machine);
}

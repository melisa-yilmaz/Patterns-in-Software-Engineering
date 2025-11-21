package de.tum.cit.aet.pse;
import java.util.ArrayList;
import java.util.List;

public class Controller {

	// TODO: implement attributes
	// TODO: implement methods
	private int currentFloor;
	private List<Integer> pool;
	private ElevatorState state;

	public Controller(int currentFloor) {
		this.currentFloor = currentFloor;
		this.pool = new ArrayList<>();
		this.state = new IdleState();
	}

    public void request(int floor) {
        if (!pool.contains(floor)) {
            pool.add(floor);
        }

        state.request(floor, this);
    }

    public void signal(int floor) {
        currentFloor = floor;
        state.signal(floor, this);
    }

	public int getNextStop() {

		if (!pool.isEmpty()) {
			Integer next = pool.get(0);
			return next;
        }

		return 0;
	}

	public ElevatorState getState() {
		return state;
	}

	public void setState(ElevatorState state) {
		this.state = state;
	}

	public int getCurrentFloor() {
		return currentFloor;
	}

	public void setCurrentFloor(int currentFloor) {
		this.currentFloor = currentFloor;
	}

	public List<Integer> getPool() {
		return pool;
	}
}

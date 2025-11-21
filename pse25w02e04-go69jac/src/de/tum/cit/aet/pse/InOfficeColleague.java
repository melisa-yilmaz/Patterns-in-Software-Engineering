package de.tum.cit.aet.pse;

public class InOfficeColleague extends Colleague {
    public InOfficeColleague(Mediator mediator, String name) {
        super(mediator, name);
    }

    public void receive(String message) {
        System.out.println(getName() + " receives: " + message);
    }

}

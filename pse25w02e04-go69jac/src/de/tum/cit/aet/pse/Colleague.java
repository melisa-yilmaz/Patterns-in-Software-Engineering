package de.tum.cit.aet.pse;

public abstract class Colleague {

    private String name;
    private Mediator mediator;

    public Colleague(Mediator mediator, String name) {
        this.name = name;
        this.mediator = mediator;
    }

    public void send(String message) {
        mediator.send(message, this);
    }

    public abstract void receive(String message);

    public Mediator getMediator() {
        return mediator;
    }

    public String getName() {
        return name;
    }
}


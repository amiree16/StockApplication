package org.example;

public abstract class Observer {
    private Object Subject;

    public Observer(Object Subject){

    }

    public abstract void update();
}

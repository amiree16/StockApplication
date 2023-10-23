package nl.rug.aoop.traderapplication;

public abstract class Observer {
    private Object subject;

    public Observer(Object subject){
        this.subject = subject;
    }
    public abstract void update();
}

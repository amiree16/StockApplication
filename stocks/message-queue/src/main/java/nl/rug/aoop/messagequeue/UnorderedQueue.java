package nl.rug.aoop.messagequeue;

import java.util.LinkedList;

public class UnorderedQueue implements MessageQueue {
    private LinkedList<Message> queue;

    public UnorderedQueue(){
        this.queue = new LinkedList<Message>();
    }

    @Override
    public void enqueue(Message message) {
        if(message != null){
            queue.add(message);
        }
    }

    @Override
    public Message dequeue() {
        return queue.poll();
    }

    @Override
    public int getSize() {
        return queue.size();
    }
}

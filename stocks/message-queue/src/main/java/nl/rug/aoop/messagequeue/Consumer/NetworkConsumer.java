package nl.rug.aoop.messagequeue.Consumer;

import nl.rug.aoop.messagequeue.Message.Message;
import nl.rug.aoop.messagequeue.MessageQueue.MessageQueue;

public class NetworkConsumer implements MQConsumer{
    private MessageQueue queue;
    public NetworkConsumer(MessageQueue queue){
        this.queue = queue;
    }

    @Override
    public Message poll() {
        return queue.dequeue();
    }
}

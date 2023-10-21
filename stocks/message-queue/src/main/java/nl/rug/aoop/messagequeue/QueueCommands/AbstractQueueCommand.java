package nl.rug.aoop.messagequeue.QueueCommands;

import nl.rug.aoop.command.Command;
import nl.rug.aoop.messagequeue.MessageQueue.MessageQueue;

import java.util.Map;

public abstract class AbstractQueueCommand implements Command {
    protected MessageQueue queue;

    public AbstractQueueCommand(MessageQueue queue){
        this.queue = queue;
    }
}

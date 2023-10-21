package nl.rug.aoop.messagequeue.QueueCommands;

import nl.rug.aoop.command.Command;
import nl.rug.aoop.messagequeue.MessageQueue.MessageQueue;

/**
 * abstract class for Queue related commands.
 */
public abstract class AbstractQueueCommand implements Command {
    /**
     * common queue field in commands.
     */
    protected MessageQueue queue;

    /**
     * constructor method.
     * @param queue queue
     */
    public AbstractQueueCommand(MessageQueue queue){
        this.queue = queue;
    }
}

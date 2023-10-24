package nl.rug.aoop.messagequeue.QueueCommands;

import nl.rug.aoop.command.Command;
import nl.rug.aoop.messagequeue.Message.Message;
import nl.rug.aoop.messagequeue.MessageQueue.MessageQueue;
import nl.rug.aoop.messagequeue.MessageQueue.ThreadSafeQueue;
import nl.rug.aoop.messagequeue.MessageQueue.UnorderedQueue;

import java.util.Map;

/**
 * MqPut command class.
 */
public class MqPutCommand implements Command {
    private UnorderedQueue messageQueue;

    /**
     * constructor method.
     * @param messageQueue messageQueue
     */

    public MqPutCommand(UnorderedQueue messageQueue){
        this.messageQueue = messageQueue;
    }

    @Override
    public void execute(Map<String, Object> parameter) {

        String head = (String) parameter.get("head");
        String body = (String) parameter.get("body");

        Message message = new Message(head,body);
        System.out.println(message.getHeader()+"pula");
        this.messageQueue.enqueue(message);
    }
}

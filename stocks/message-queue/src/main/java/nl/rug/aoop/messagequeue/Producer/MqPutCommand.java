package nl.rug.aoop.messagequeue.Producer;

import nl.rug.aoop.command.Command;
import nl.rug.aoop.messagequeue.Message.Message;
import nl.rug.aoop.messagequeue.MessageQueue.MessageQueue;

import java.util.Map;

/**
 * MqPut command class.
 */
public class MqPutCommand implements Command {
    private MessageQueue messageQueue;

    /**
     * constructor method.
     * @param messageQueue messageQueue
     */

    public MqPutCommand(MessageQueue messageQueue){
        this.messageQueue = messageQueue;
    }

    @Override
    public void execute(Map<String, Object> parameter) {

        String head = (String) parameter.get("head");
        String body = (String) parameter.get("body");

        Message message = new Message(head,body);
        messageQueue.enqueue(message);
    }
}

package nl.rug.aoop.messagequeue.QueueCommands;

import nl.rug.aoop.messagequeue.Message.Message;
import nl.rug.aoop.messagequeue.MessageQueue.MessageQueue;

import java.util.Map;

/**
 * MqPut command class.
 */
public class MqPutCommand extends AbstractQueueCommand {
    private MessageQueue messageQueue;

    /**
     * constructor method.
     * @param queue messageQueue
     */

    public MqPutCommand(MessageQueue queue){
        super(queue);
    }

    @Override
    public void execute(Map<String, Object> parameter) {

        String head = (String) parameter.get("head");
        String body = (String) parameter.get("body");
        Integer id = (Integer) parameter.get("id");
        body = body + " " + id;

        Message message = new Message(head,body);

        queue.enqueue(message);
    }
}

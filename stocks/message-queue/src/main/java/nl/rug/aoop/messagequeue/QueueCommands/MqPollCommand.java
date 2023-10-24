package nl.rug.aoop.messagequeue.QueueCommands;

import nl.rug.aoop.messagequeue.Message.Message;
import nl.rug.aoop.messagequeue.MessageQueue.MessageQueue;

import java.util.Map;

public class MqPollCommand extends AbstractQueueCommand{

    public MqPollCommand(MessageQueue queue){
        super(queue);
    }
    @Override
    public void execute(Map<String, Object> params) {
        Message message = queue.dequeue();
    }
}

package nl.rug.aoop.messagequeue.Producer;

import nl.rug.aoop.command.Command;

import java.util.Map;

/**
 * MqPut command class.
 */
public class MqPutCommand implements Command {
    private Producer producer;
    public MqPutCommand(Producer producer){
        this.producer = producer;
    }
    @Override
    public void execute(Map<String, Object> parameter) {
        //producer.put(parameter.get());

    }
}

package nl.rug.aoop.messagequeue.QueueCommands;

import nl.rug.aoop.command.AbstractCommandHandlerFactory;
import nl.rug.aoop.command.CommandHandler;
import nl.rug.aoop.messagequeue.MessageQueue.MessageQueue;

/**
 * MQProducer Command handler class.
 */

public class MqProducerCommandHandler implements AbstractCommandHandlerFactory {
    private MessageQueue queue;

    /**
     * constructor method.
     * @param queue queue
    */

    public MqProducerCommandHandler(MessageQueue queue){
        this.queue = queue;
    }


    /**
     * createCommandHandler method.
     * @return CommandHandler.
     */


    @Override
    public CommandHandler createCommandHandler() {
        CommandHandler commandHandler = new CommandHandler();
        commandHandler.registerCommand("MqPut", new MqPutCommand(queue));
        commandHandler.registerCommand("MqPoll", new MqPollCommand(queue));
        return commandHandler;
    }
}

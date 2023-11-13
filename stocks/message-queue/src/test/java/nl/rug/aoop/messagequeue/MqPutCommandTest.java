package nl.rug.aoop.messagequeue;

import lombok.extern.slf4j.Slf4j;
import nl.rug.aoop.command.Command;
import nl.rug.aoop.command.CommandHandler;
import nl.rug.aoop.messagequeue.Message.Message;
import nl.rug.aoop.messagequeue.MessageQueue.MessageQueue;
import nl.rug.aoop.messagequeue.MessageQueue.ThreadSafeQueue;
import nl.rug.aoop.messagequeue.QueueCommands.MqProducerCommandHandler;
import nl.rug.aoop.messagequeue.QueueCommands.MqPutCommand;
import nl.rug.aoop.networking.Client.Client;
import nl.rug.aoop.networking.Server.Communicator;
import nl.rug.aoop.networking.Server.Server;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.Mockito;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

@Slf4j
public class MqPutCommandTest {
    private Command mqPutCommand;
    private MessageQueue queue;

    @BeforeEach
    public void setUp(){
        queue = new ThreadSafeQueue();
        mqPutCommand = new MqPutCommand(queue);
    }

    @Test
    public void ConstructorTest(){
        assertNotNull(mqPutCommand);
    }
}

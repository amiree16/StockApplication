package nl.rug.aoop.messagequeue;

import nl.rug.aoop.messagequeue.MessageQueue.Message;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;


public class TestMessage {

    private Message message;
    private String messageHeader;
    private String messageBody;


    @BeforeEach
    void setUp() {
        messageHeader = "header";
        messageBody = "body";
        message = new Message(messageHeader, messageBody);
    }


    @Test
    void testMessageConstructor() {
        assertEquals(messageHeader, message.getHeader());
        assertEquals(messageBody, message.getBody());
        assertNotNull(message.getTimestamp());
    }

    @Test
    void testMessageImmutable() {
        List<Field> fields = List.of(Message.class.getDeclaredFields());
        fields.forEach(field -> {
            assertTrue(Modifier.isFinal(field.getModifiers()), field.getName() + " is not final");
        });
    }

    @Test
    void testJsonMethods() {
        String json = message.toJson();
        Message message1 = Message.fromJson(json);
        assertEquals(message1.getHeader(), message.getHeader());
        assertEquals(message1.getBody(), message.getBody());
        assertEquals(message1.getTimestamp(), message.getTimestamp());
    }

    @Test
    public void testToJsonAndFromJson() {
        Message originalMessage = new Message("header", "body");

        String json = originalMessage.toJson();
        Message deserializedMessage = Message.fromJson(json);

        assertNotNull(deserializedMessage);
        assertEquals(originalMessage.getHeader(), deserializedMessage.getHeader());
        assertEquals(originalMessage.getBody(), deserializedMessage.getBody());
        assertEquals(originalMessage.getTimestamp(), deserializedMessage.getTimestamp());
    }
}

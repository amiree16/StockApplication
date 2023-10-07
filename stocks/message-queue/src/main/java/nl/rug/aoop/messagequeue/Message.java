package nl.rug.aoop.messagequeue;

import com.google.gson.Gson;
import lombok.Getter;
import java.time.LocalDateTime;

/**
 * Message class.
 */

@Getter
public class Message implements Comparable<Message>{
    private final String header;
    private final String body;
    private final LocalDateTime timestamp;

    /**
     * Constructor method.
     * @param messageHeader header
     * @param messageBody body
     */
    public Message(String messageHeader, String messageBody) {
        this.header = messageHeader;
        this.body = messageBody;
        this.timestamp = LocalDateTime.now();
    }
    @Override
    public int compareTo(Message other) {
        return this.timestamp.compareTo(other.timestamp);
    }

    public static Message fromJson(String json) {
        Gson gson = new Gson();
        return gson.fromJson(json, Message.class);
    }
    public String toJson() {
        Gson gson = new Gson();
        return gson.toJson(this);
    }
}

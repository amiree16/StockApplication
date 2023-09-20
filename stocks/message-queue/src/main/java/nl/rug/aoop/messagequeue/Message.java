package nl.rug.aoop.messagequeue;

import lombok.Getter;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

/**
 * Message class.
 */
@Getter
public class Message {
    private final String header;
    private final String body;
    private final LocalDateTime timestamp;
    private static final Set<LocalDateTime> EXISTING_TIMESTAMPS = new HashSet<>();

    /**
     * Constructor method.
     * @param messageHeader header
     * @param messageBody body
     */
    public Message(String messageHeader, String messageBody) {
        this.header = messageHeader;
        this.body = messageBody;
        this.timestamp = generateUniqueTimestamp();

    }

    /**
     * A method that makes sure that the timestamp is unique by extanding it to the nanosecond.
     * @return the unique timestamp
     */
    private static LocalDateTime generateUniqueTimestamp() {
        LocalDateTime newTimestamp = LocalDateTime.now();
        while (EXISTING_TIMESTAMPS.contains(newTimestamp)) {
            newTimestamp = newTimestamp.plusNanos(1);
        }
        EXISTING_TIMESTAMPS.add(newTimestamp);
        return newTimestamp;
    }
}

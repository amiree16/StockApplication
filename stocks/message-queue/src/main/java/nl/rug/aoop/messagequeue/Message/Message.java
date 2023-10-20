package nl.rug.aoop.messagequeue.Message;

import com.google.gson.*;
import java.lang.reflect.Type;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import lombok.Getter;

/**
 * Message class.
 */
@Getter
public class Message implements Comparable<Message> {
    private final  String header;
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

    public String getHeader() {
        return header;
    }

    public String getBody() {
        return body;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    @Override
    public int compareTo(Message other) {
        return this.timestamp.compareTo(other.getTimestamp());
    }

    /**
     * method to return a message class as a json string.
     * @return json
     */
    public String toJson(){
        Gson GSON = new GsonBuilder()
                .registerTypeAdapter(LocalDateTime.class, new LocalDateTimeSerializer())
                .registerTypeAdapter(LocalDateTime.class, new LocalDateTimeDeserializer())
                .create();
        return GSON.toJson(this);
    }

    /**
     * static method to be able to create message objects given a json string.
     * @param json json
     * @return message
     */
    public static Message fromJson(String json){
        Gson GSON = new GsonBuilder()
                .registerTypeAdapter(LocalDateTime.class, new LocalDateTimeSerializer())
                .registerTypeAdapter(LocalDateTime.class, new LocalDateTimeDeserializer())
                .create();
        return GSON.fromJson(json, Message.class);
    }

    private static class LocalDateTimeSerializer implements JsonSerializer<LocalDateTime> {
        private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ISO_LOCAL_DATE_TIME;

        @Override
        public JsonElement serialize(LocalDateTime localDateTime, Type type,
                                     JsonSerializationContext jsonSerializationContext) {
            return new JsonPrimitive(FORMATTER.format(localDateTime));
        }
    }

    private static class LocalDateTimeDeserializer implements JsonDeserializer<LocalDateTime> {
        private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ISO_LOCAL_DATE_TIME;

        @Override
        public LocalDateTime deserialize(JsonElement jsonElement, Type type, JsonDeserializationContext
                jsonDeserializationContext) throws JsonParseException {
            return LocalDateTime.parse(jsonElement.getAsString(), FORMATTER);
        }
    }
}

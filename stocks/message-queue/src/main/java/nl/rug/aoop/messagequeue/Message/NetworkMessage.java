package nl.rug.aoop.messagequeue.Message;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import lombok.Getter;

/**
 * network message class.
 */
@Getter
public class NetworkMessage {
    private final String header;
    private final String body;

    /**
     * constructor method.
     * @param message message
     */

    public NetworkMessage(Message message){
        this.header = "MqPut";
        this.body = message.toJson();
    }

    /**
     * toJson method.
     * @return json string
     */

    public String toJson(){
        Gson gson = new GsonBuilder().create();
        return gson.toJson(this);
    }

    /**
     * fromJson method.
     * @param json json
     * @return NetworkMessage
     */

    public static NetworkMessage fromJsonWrap(String json){
        Gson gson = new GsonBuilder().create();
        return gson.fromJson(json, NetworkMessage.class);
    }

}

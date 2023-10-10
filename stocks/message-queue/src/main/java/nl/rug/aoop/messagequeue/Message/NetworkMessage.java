package nl.rug.aoop.messagequeue.Message;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

/**
 * network message class.
 */
public class NetworkMessage {
    private final String header;
    private final String body;

    /**
     * constructor method.
     * @param header header
     * @param body body
     */

    public NetworkMessage(String header, String body){
        this.header = header;
        this.body = body;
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

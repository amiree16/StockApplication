package nl.rug.aoop.traderapplication;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.dataformat.yaml.YAMLFactory;
import lombok.extern.slf4j.Slf4j;
import nl.rug.aoop.messagequeue.Message.Message;
import nl.rug.aoop.messagequeue.Message.NetworkMessage;
import nl.rug.aoop.messagequeue.Producer.NetworkProducer;
import nl.rug.aoop.networking.Client.Client;
import rug.nl.aoop.stockapplication.Trader;
import rug.nl.aoop.stockapplication.TradersList;

import java.io.IOException;
import java.net.InetSocketAddress;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
public class TraderApp {
    private List<Trader> listOfTraders;

    public TraderApp() {
        listOfTraders = new ArrayList<>();
        ObjectMapper mapper = new ObjectMapper(new YAMLFactory());
        mapper.findAndRegisterModules();
        try {
            // Read the traders.yaml file into a List of Trader objects
            List<Trader> traders = mapper.readValue(
                    Path.of("stocks/StockApplication/src/main/resources/data/traders.yaml").toFile(),
                    new TypeReference<List<Trader>>() {}
            );
            listOfTraders.addAll(traders); // Add all traders from the file to your list
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    public void start() {
        /*
        try {
            Client client = new Client(new InetSocketAddress("localhost", 6200));
            NetworkProducer networkProducer = new NetworkProducer(client);
            Message message = new Message("Buy", "TSLA 30" + listOfTraders.get(1).getId());
            networkProducer.put(message);

        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        // This will run your client in a new thread
*/
    }

}

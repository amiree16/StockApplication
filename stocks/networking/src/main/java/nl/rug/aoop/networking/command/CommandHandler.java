package nl.rug.aoop.networking.command;

import lombok.extern.slf4j.Slf4j;

import java.util.HashMap;
import java.util.Map;

@Slf4j
public class CommandHandler {
    private Map<String, Command> commandMap;

    public CommandHandler(){
        this.commandMap = new HashMap<>();
    }
    public void registerCommand(String command, Command commandClass){
        this.commandMap.put(command, commandClass);

    }

    public String execute(String command){
        if(commandMap.containsKey(command)){
            Command command1 = commandMap.get(command);
            command1.execute();
            return "Executed" + command;

        }
        log.info("Client asked for command but it doesn't exist" + command);
        return "command not found";
    }
}

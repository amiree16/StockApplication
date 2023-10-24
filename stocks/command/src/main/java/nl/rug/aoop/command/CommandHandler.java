package nl.rug.aoop.command;

import lombok.Getter;
import lombok.extern.slf4j.Slf4j;
import java.util.HashMap;
import java.util.Map;

/**
 * CommandHandler class.
 */
@Slf4j
@Getter
public class CommandHandler{
    private Map<String, Command> commandMap;
    /**
     * Constructor method.
     */

    public CommandHandler(){
        this.commandMap = new HashMap<>();
    }
    /**
     * registerCommand method.
     * @param command command
     * @param commandClass commandClass
     */

    public void registerCommand(String command, Command commandClass){
        this.commandMap.put(command, commandClass);
    }

    /**
     * handleCommand method.
     * @param command command
     * @param params params
     */
    //The map is used for the command and the interface that implements the command

    public void handleCommand(String command, Map<String, Object> params){
        if(commandMap.containsKey(command)){
            Command command1 = commandMap.get(command);
            command1.execute(params);
        }
        else {
            log.info("Client asked for command but it doesn't exist" + command);
        }
    }
}

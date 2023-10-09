package nl.rug.aoop.command.command;

import lombok.extern.slf4j.Slf4j;

import java.util.HashMap;
import java.util.Map;

/**
 * CommandHandler class.
 */
@Slf4j
public class CommandHandler {
    private Map<String, Command> commandMap;
    /**
     * Constructor method.
     */
    public CommandHandler(){this.commandMap = new HashMap<>();}
    /**
     * registerCommand method.
     * @param command command
     * @param commandClass commandClass
     */
    public void registerCommand(String command, Command commandClass){

        this.commandMap.put(command, commandClass);
    }
    /**
     * execute method.
     * @param command command
     * @return string
     */
    public String execute(String command, Map<String, Object> parameter){
        if(commandMap.containsKey(command)){
            Command command1 = commandMap.get(command);
            command1.execute(parameter);
            return "Executed" + command;
        }
        log.info("Client asked for command but it doesn't exist" + command);
        return "command not found";
    }
}

package nl.rug.aoop.command.command;

import java.util.Map;

/**
 * Command interface.
 */
public interface Command {
    /**
     * execute method.
     */
    void execute(Map<String, Object> params);
}


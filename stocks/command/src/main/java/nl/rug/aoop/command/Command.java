package nl.rug.aoop.command;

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


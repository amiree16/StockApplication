package nl.rug.aoop.command;

import java.util.Map;

/**
 * Command interface.
 */
public interface Command {
    /**
     * execute method.
     * @param params params
     */
    void execute(Map<String, Object> params);
}


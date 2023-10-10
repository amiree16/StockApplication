package nl.rug.aoop.command;

import java.util.Map;

/**
 * Command interface.
 */
public interface CommandInterface {
    /**
     * execute method.
     */
    void execute(Map<String, Object> params);
}


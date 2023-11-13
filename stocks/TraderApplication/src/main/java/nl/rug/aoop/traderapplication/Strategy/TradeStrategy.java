package nl.rug.aoop.traderapplication.Strategy;

import java.util.Map;

/**
 * trade strategy interface.
 */
public interface TradeStrategy {
    /**
     * generate trade strategy method.
     * @return strategy
     */
    Map<String, Object> generateTradeStrategy();
}

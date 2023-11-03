module TraderApplication {
    requires static lombok;
    requires networking;
    requires messagequeue;
    requires StockApplication;
    requires stock.market.ui;
    requires com.fasterxml.jackson.databind;
    requires com.fasterxml.jackson.dataformat.yaml;
    requires org.slf4j;
}
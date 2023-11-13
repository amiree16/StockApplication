module networking {
    exports nl.rug.aoop.networking.Client to messagequeue, TraderApplication, StockApplication;
    exports nl.rug.aoop.networking.Server to messagequeue, StockApplication;
    requires static lombok;
    requires org.slf4j;
    requires org.mockito;
}
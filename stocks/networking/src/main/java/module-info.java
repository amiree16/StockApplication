module networking {
    exports nl.rug.aoop.networking.Client to messagequeue;
    exports nl.rug.aoop.networking.Server to messagequeue;
    exports nl.rug.aoop;
    requires static lombok;
    requires org.slf4j;
    requires org.mockito;
}
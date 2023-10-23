module messagequeue {
    exports nl.rug.aoop.messagequeue.MessageQueue;
    exports nl.rug.aoop.messagequeue;
    requires static lombok;
    requires org.slf4j;
    requires com.google.gson;
    requires command;
    requires networking;
}
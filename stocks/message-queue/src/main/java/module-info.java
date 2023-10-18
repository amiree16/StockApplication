module messagequeue {
    requires static lombok;
    requires org.slf4j;
    requires com.google.gson;
    requires command;
    requires networking;
    exports nl.rug.aoop.messagequeue.MessageQueue;
    exports nl.rug.aoop.messagequeue.Producer;
    exports nl.rug.aoop.messagequeue.Consumer;
    exports nl.rug.aoop.messagequeue.Message;
}
module messagequeue {
    exports nl.rug.aoop.messagequeue.MessageQueue;
    exports nl.rug.aoop.messagequeue;
    exports nl.rug.aoop.messagequeue.Message;
    exports nl.rug.aoop.messagequeue.Producer;
    exports nl.rug.aoop.messagequeue.QueueCommands;
    requires static lombok;
    requires org.slf4j;
    requires com.google.gson;
    opens nl.rug.aoop.messagequeue.Message to com.google.gson;
    requires command;
    requires networking;
}
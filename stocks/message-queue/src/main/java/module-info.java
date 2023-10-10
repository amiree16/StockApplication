module messagequeue {
    requires static lombok;
    requires com.google.gson;
    opens nl.rug.aoop.messagequeue to com.google.gson;
    exports nl.rug.aoop.messagequeue;
    exports nl.rug.aoop.messagequeue.Consumer;
    opens nl.rug.aoop.messagequeue.Consumer to com.google.gson;
    exports nl.rug.aoop.messagequeue.Producer;
    opens nl.rug.aoop.messagequeue.Producer to com.google.gson;
    exports nl.rug.aoop.messagequeue.MessageQueue;
    opens nl.rug.aoop.messagequeue.MessageQueue to com.google.gson;
}
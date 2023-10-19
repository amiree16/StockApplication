module messagequeue {
        requires static lombok;
        requires com.google.gson;
        requires command;
        exports nl.rug.aoop.messagequeue.MessageQueue;
        exports nl.rug.aoop.messagequeue.Producer;
        exports nl.rug.aoop.messagequeue.Consumer;
        exports nl.rug.aoop.messagequeue.Message;
}
package nl.rug.aoop.command;

import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.Mockito;

import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

@Slf4j
public class CommandHandlerTest {
   private Command command1;
   private Command command2;
   private CommandHandler commandHandler;

   @BeforeEach
   public void setUp(){
       commandHandler = new CommandHandler();
       command1 = new Hello("test1");
       command2 = new GoodBye("test2");
   }

   @Test
   public void testConstructingCommandHandler(){
       assertNotNull(commandHandler);
   }

   @Test
   public void testRegisteringCommands(){
       commandHandler.registerCommand("hello", command1);
       commandHandler.registerCommand("goodbye", command2);
       assertEquals(commandHandler.getCommandMap().get("hello"), command1);
       assertEquals(commandHandler.getCommandMap().get("goodbye"), command2);
   }
/*
   @Test
   public void testExecutingCommands(){
       commandHandler = Mockito.mock(CommandHandler.class);
       Mockito.verify(commandHandler).handleCommand("hello", null);
   }
 */

   /**
    * test command class 1.
    */
   private class Hello implements Command{
       private String name;

       public Hello(String name){
           this.name = name;
       }

       @Override
       public void execute(Map<String, Object> params) {
           name = "hello" + name;
       }
   }

   /**
    * test command class 2.
    */
   private class GoodBye implements Command{
       private String name;

       public GoodBye(String name){
           this.name = name;
       }

       @Override
       public void execute(Map<String, Object> params) {
           name = "goodbye" + name;
       }
   }
}

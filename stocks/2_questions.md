# Question 1

In the assignment, you had to create a `MessageHandler` interface. Please answer the following two questions:

1. Describe the benefits of using this `MessageHandler` interface. (~50-100 words)
2. Instead of creating an implementation of `MessageHandler` that invokes a command handler, we could also pass the command handler to the client/server directly without the middle man of the `MessageHandler` implementation. What are the implications of this? (~50-100 words)
___

**Answer**:
1. Using the handleMessage interface makes it clear what methods a client or server must implement for message handling. As your system grows, you can easily extend its functionality by creating new classes that implement the messageHandler interface. You can pass an implementation of the messageHandler interface to various parts of your application, allowing to easily switch between different implementations, which is useful for testing.
2. Client and server become more interdependent. If you need to change something, it may require changes to both the client and server code. You may end up duplicating code for message handling across different parts of your application, when various parts of a project need to handle a message in the same way. As the system grows and changes, it might be difficult to adapt without making big changes.
___

# Question 2

One of your colleagues wrote the following class:

```java
public class RookieImplementation {

    private final Car car;

    public RookieImplementation(Car car) {
        this.car = car;
    }

    public void carEventFired(String carEvent) {
        if("steer.left".equals(carEvent)) {
            car.steerLeft();
        } else if("steer.right".equals(carEvent)) {
            car.steerRight();
        } else if("engine.start".equals(carEvent)) {
            car.startEngine();
        } else if("engine.stop".equals(carEvent)) {
            car.stopEngine();
        } else if("pedal.gas".equals(carEvent)) {
            car.accelerate();
        } else if("pedal.brake".equals(carEvent)) {
            car.brake();
        }
    }
}
```

This code makes you angry. Briefly describe why it makes you angry and provide the improved code below.

___

**Answer**:

This code makes me angry due to all the if statements to execute different commands of a car. A better approach would be to use a command pattern.
This is when Commands are classes which implement a Command interface hence you could just call execute and depending on the class, different commands will be
executed. Then, so we don't have to build a set of command classes every time, we create a command handler class, which builds the functionality of a specific object,
and then ...

Improved code:

```java
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public interface Command {
	void execute(Map<String, Command> params);
}

public class CommandHandler implements Command {
	private Map<String, Command> commandMap;

	public CommandHandler() {
		this.commandMap = new HashMap<>();
	}

	public void registerCommand(String command, Command command) {
		this.commandMap.put(command, commandClass);
	}

	@Override
	public void execute(String command, Map<String, object> params) {
		if (commandMap.containsKey(command)) {
			commandMap.get(command).execute(params);
		} else {
			System.out.println("Error");
		}
	}

}

public class SteerLeft implements Command {
	private Car car;

	public SteerLeft(Car car) {
		this.car = car;
	}

	@Override
	public void execute() {
		this.car.steerLeft();
	}
}

public class SteerRight implements Command {
	private Car car;

	public SteerRight(Car car) {
		this.car = car;
	}

	@Override
	public void execute() {
		this.car.steerRight();
	}
}

public class StartEngine implements Command {
	private Car car;

	public StartEngine(Car car) {
		this.car = car;
	}

	@Override
	public void execute() {
		this.car.startEnigne();
	}
}

public class StopEngine implements Command {
	private Car car;

	public StopEngine(Car car) {
		this.car = car;
	}

	@Override
	public void execute() {
		this.car.stopEngine();
	}
}

public class Accelerate implements Command {
	private Car car;

	public Accelerate(Car car) {
		this.car = car;
	}

	@Override
	public void execute() {
		this.car.accelerate();
	}
}

public class Brake implements Command {
	private Car car;

	public Brake(Car car) {
		this.car = car;
	}

	@Override
	public void execute() {
		this.car.brake();
	}
}

public class Main {
	public static void main() {
		Car car = new Car(/*car constructor parameters*/);
		CommandHandler carCommandHandler = new CommandHandler();
		carCommandHandler.registerCommand("steerLeft", new SteerLeft(car));
		carCommandHandler.registerCommand("steerRight", new SteerRight(car));
		carCommandHandler.registerCommand("startEngine", new StartEngine(car));
		carCommandHandler.registerCommand("stopEngine", new StopEngine(car));
		carCommandHandler.registerCommand("accelerate", new Accelerate(car));
		carCommandHandler.registerCommand("brake", new Brake(car));

		Scanner scanner = new Scanner(System.in);
		String command = scanner.nextLine();
        	carCommandHandler.execute(command);
        
	}
}

```
___

# Question 3

You have the following exchange with a colleague:

> **Colleague**: "Hey, look at this! It's super handy. Pretty simple to write custom experiments."

```java
class Experiments {
    public static Model runExperimentA(DataTable dt) {
        CommandHandler commandSequence = new CleanDataTableCommand()
            .setNext(new RemoveCorrelatedColumnsCommand())
            .setNext(new TrainSVMCommand())

        Config config = new Options();
        config.set("broadcast", true);
        config.set("svmdatatable", dt);

        commandSequence.handle(config);

        return (Model) config.get("svmmodel");
    }

    public static Model runExperimentB() {
        CommandHandler commandSequence = new CleanDataTableCommand()
            .setNext(new TrainSGDCommand())

        Config config = new Options();
        config.set("broadcast", true);
        config.set("sgddatatable", dt);

        commandSequence.handle(config);

        return (Model) config.get("sgdmodel");
    }
}
```

> **Colleague**: "I could even create this method to train any of the models we have. Do you know how Jane did it?"

```java
class Processor {
    public static Model getModel(String algorithm, DataTable dt) {
        CommandHandler commandSequence = new TrainSVMCommand()
            .setNext(new TrainSDGCommand())
            .setNext(new TrainRFCommand())
            .setNext(new TrainNNCommand())

        Config config = new Options();
        config.set("broadcast", false);
        config.set(algorithm + "datatable", dt);

        commandSequence.handle(config);

        return (Model) config.get(algorithm + "model");
    }
}
```

> **You**: "Sure! She is using the command pattern. Easy indeed."
>
> **Colleague**: "Yeah. But look again. There is more; she uses another pattern on top of it. I wonder how it works."

1. What is this other pattern? What advantage does it provide to the solution? (~50-100 words)

2. You know the code for `CommandHandler` has to be a simple abstract class in this case, probably containing four methods:
- `CommandHandler setNext(CommandHandler next)` (implemented in `CommandHandler`),
- `void handle(Config config)` (implemented in `CommandHandler`),
- `abstract boolean canHandle(Config config)`,
- `abstract void execute(Config config)`.

Please provide a minimum working example of the `CommandHandler` abstract class.

___

**Answer**:

1. The builder pattern is also used in this code while instantiating the trainSVMCommand. If you have a large complex class and have very specific configurations of it, then it will prove to be benficial as you might not even need to use all the class fields. Furthermore subclasses could lead to undesirable differences between classes and many constructors, if you'd rather that alternative approach will make the code cluttered and unreadable. 

2.
	```java
	public abstract class CommandHandler {
    private CommandHandler next;

    public CommandHandler setNext(CommandHandler next) {
        this.next = next;
        return next;
    }

    public void handle(Config config) {
        if (canHandle(config)) {
            execute(config);
        }

        if (next != null) {
            next.handle(config);
        }
    }
    abstract boolean canHandle(Config config);
    abstract void execute(Config config);
	}

	```
___

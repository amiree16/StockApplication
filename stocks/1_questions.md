# Question 1

Suppose you are developing a similar (if not identical) project for a company. One teammate poses the following:

> "We do not have to worry about logging. The application is very small and tests should take care of any potential bugs. If we really need it, we can print some important data and just comment it out later."

Do you agree or disagree with the proposition? Please elaborate on your reason to agree or disagree. (~50-100 words)

___

**Answer**:

I disagree with the statement above as I think logging is important regardless of the project size. It provides a record of behavior of an application which is always useful for debugging and troubleshooting. Furthermore, tests focus on expected behavior whilst logging catches unexpected issues. Furthermore, proper logging contributes to code’s maintainability and scalability.  Commenting out debugging statements can start to become confusing in larger scale projects hence logging and its flexibility is much more friendly for the developer.

___

# Question 2

Suppose you have the following `LinkedList` implementation:

![LinkedList](images/LinkedList.png)

How could you modify the `LinkedList` class so that the value could be any different data type? Preferably, provide the code of the modified class in the answer.
___

**Answer**:
I would modify the Node class using generalisation such that any Object could be an element of the list. Then I would have to adapt the LinkedList class based on the new Node class.

```java
public class Node {
    private Object value;
    private Node next;

    public Node(Object value) {
        this.value = value;
        this.next = null;
    }

    public Object getValue() {
        return value;
    }

    public Node getNext() {
        return next;
    }
}

public class LinkedList {
    private Node head;
    private int size;
    
    public LinkedList(){
        head = null;
        size = 0;
    }
    
    public void insert(Object value){
        size++;
        Node end = head;
        while(end.getNext() != null){
            end = end.getNext();
        }
        end.getNext() = new Node(value);
    }
    
    public void delete(Object value){
        size--;
        Node place = head;
        boolean done = false;
        if(place.getValue() == value){
            head = head.getNext();
            return;
        }
        while(place.getNext() != null && !done) {
            if (place.getNext().getValue() == value) {
                place.getNext() = place.getNext().getNext();
                return;
            }
        }
    }
    
    public int getSize() {
        return size;
    }
}
```

___

# Question 3

How is Continuous Integration applied to (or enforced on) your assignment? (~30-100 words)

___

**Answer**:

Continuous Integration is applied to our assignment Code quality checks for example. We have to pass the maven clean compile that has certain style standards that need to be ensured for the project to pass. This includes small things such as the size of class methods and javadoc comments which later on help us with maintainability and scalability, such that when the project grows with the next assignments, it makes it easier for us as developers to keep track and follow our work.
___

# Question 4

One of your colleagues wrote the following class:

```java
import java.util.*;

public class MyMenu {

    private Map<Integer, PlayerAction> actions;

    public MyMenu() {
        actions = new HashMap<>();
        actions.put(0, DoNothingAction());
        actions.put(1, LookAroundAction());
        actions.put(2, FightAction());
    }

    public void printMenuOptions(boolean isInCombat) {
        List<String> menuOptions = new ArrayList<>();
        menuOptions.add("What do you want to?");
        menuOptions.add("\t0) Do nothing");
        menuOptions.add("\t1) Look around");
        if(isInCombat) {
            menuOptions.add("\t2) Fight!");
        }
        menuOptions.forEach(System.out::println);
    }

    public void doOption() {
        int option = getNumber();
        if(actions.containsKey(option)) {
            actions.get(option).execute();
        }
    }

    public int getNumber() {
        Scanner scanner = new Scanner(System.in);
        return scanner.nextInt();
    }
}
```
List at least 2 things that you would improve, how it relates to test-driven development and why you would improve these things. Provide the improved code below.

___

**Answer**:

- The first problem with the code is that it initializes the "actions" map inside the constructor. This makes the code harder to test. A better implementation would be to make it more abstract and initialize it in the "MyMenu" class.
- The second problem is that we declare the variable in which we store the input inside a getter and not declare it as a field in the class. This makes handling the input and testing the code much more difficult. A simple solution would be to declare this as a field in the "MyMenu" class.

Improved code:

```java
import java.util.*;

public class MyMenu {

    private Map<Integer, PlayerAction> actions = new HashMap<>();
    Scanner scanner = new Scanner(System.in);

    public MyMenu() {
        actions.put(0, DoNothingAction());
        actions.put(1, LookAroundAction());
        actions.put(2, FightAction());
    }

    public void printMenuOptions(boolean isInCombat) {
        List<String> menuOptions = new ArrayList<>();
        menuOptions.add("What do you want to?");
        menuOptions.add("\t0) Do nothing");
        menuOptions.add("\t1) Look around");
        if(isInCombat) {
            menuOptions.add("\t2) Fight!");
        }
        menuOptions.forEach(System.out::println);
    }

    public void doOption() {
        int option = getNumber();
        if(actions.containsKey(option)) {
            actions.get(option).execute();
        }
    }

    public int getNumber() {
        return scanner.nextInt();
    }
}
```
___
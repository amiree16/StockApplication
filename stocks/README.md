<br />
<p align="center">
  <h1 align="center">Stock Market Simulation</h1>

  <p align="center">
    < Report on the Stock Market Assignment>
  </p>


## Table of Contents

* [About the Project](#about-the-project)
  * [Built With](#built-with)
* [Getting Started](#getting-started)
  * [Prerequisites](#prerequisites)
  * [Installation](#installation)
  * [Running](#running)
* [Modules](#modules)
* [Notes](#notes)
* [Evaluation](#evaluation)
* [Extras](#extras)

## About The Project

<!-- Add short description about the project here -->
The project is attempting to recreate a basic stock application and a basic trader application. The two applications
are linked together using a basic implementation of the network.

## Getting Started

To get a local copy up and running follow these simple steps.

### Prerequisites

* [Java 17](https://www.oracle.com/java/technologies/javase/jdk17-archive-downloads.html) or higher
* [Maven 3.6](https://maven.apache.org/download.cgi) or higher

### Installation

1. Navigate to the `stocks` directory
2. Clean and build the project using:
```sh
mvn install
```

### Running

<!--
Describe how to run your program here. These should be a few very simple steps.
-->

In order to run our application, we only need to start the main classes in the two applications. Keep in mind that you always need to run the stock application main first
because in the stock application we initialize our server.

## Modules

<!--
Describe each module in the project, what their purpose is and how they are used in your program. Try to aim for at least 100 words per module.

-->
Command module:

The command module implements the Command Pattern. We use this pattern in our code to make it easier to add more commands if we wish to in our application.
The pattern works by having an interface with an "execute" method that executes any command we would create. We map a key word with a class that implements the logic behind the command and the "execute" interface.
This way, we can execute any command using a single method which makes it very easy to maintain, and improves the readability of the program.

Message Queue module:

The message queue module is used to implement the queue that we are going to use in this assignment. We implement a queue that is thread safe which means that it is impossible
for multiple threads to access it at the same time. This feature of the queue is extremly important because we use it in our queue of bids and asks. In this queue, all the traders
are going to enqueue and dequeue messages and they may attempt to do this at the same time. This could give us a lot of errors, but we handle it with a Priority Blocking Queue.
We also implement a producer and consumer which are two classes that are able to add elements to the queue, respectively to take elements from the queue.
One of the most important classes of this module is the HandleCommand class which handles when a command is put in the queue by breaking it down in parameters and passing it to the command module.

Networking module:

The networking module is created to have the behaviour of a library. Just like the command module, it does not have any dependency to other modules. We use the networking
to create a basic implementation of a server which interacts with different users that connect to it. Whenever a new user connects to the server we create a client and a client handler.
The client is used to handle the user and the client handler is used to handle the server. The reason for this is that the server and user are not allowed to communicate directly with one another for security reasons.
The purpose of this module is to send information from the user to the server and vice versa in a safe and easy way. This module is used in our program to send information between the stock exchange adn the traders.
For example, we use it to update the traders of any changes in the stock market, we use it to place bids/asks in the stock exchange and so on.


Stock Application module:

This is the module that handles the stock exchange. This module contains all the functionality of the stock market. The purpose of this module is to create a stock exchange, which
is able to display all important information to the users. The data of this UI is updated every time the stock exchange is changed. We are also implementing all the logic behind 
buying or selling orders, matching these commands against already existing ones trying to solve them. The stock exchange is also responsible of updating all the data when a match for our orders is found, 
but also updating all the traders in the traders application. We update them by sending json strings over the network with all the necessary information to update each trader with the changes made with their own info
but also with the data on stock exchange.

Trader Application module:
This module is in charge of creating trader bots that interact with our stock exchange, creating a strategy for buying/selling and handling the information that we receive from the stock application.
These features work as follows: the trader bots interact with the stock application using the network. For each trader both we create a client that connects to the server on which the stock application works.
By doing this we are able to receive information and updates from the stock application. The strategy we use to create orders is a random strategy. We choose a random command at random(buy/sell).
After that, we choose a stock to buy or one to sell, but we need to be able to sell only those that are in the traders stock portfolio. we also choose a random amount of stocks based on our funds when we buy, and based on how many stocks we have when we sell.
The last thing we need to do, is choose a limit price an upper limit when we buy and a lower limit when we sell.
## Design

<!--
List all the design patterns you used in your program. For every pattern, describe the following:
- Where it is used in your application.
- What benefit it provides in your application. Try to be specific here. For example, don't just mention a pattern improves maintainability, but explain in what way it does so.
-->
Command Pattern:

One of the most important design patterns we have implemented is the command pattern. This design patterns is used in our application to create commands that can be applied to our stock exchange.
Using this pattern we have implemented the buy and sell commands which were a key part of the project. The benefits of this design pattern is that by calling a single method, we can execute an infinite amount of commands.
As long as we register the command and create a class with the logic behind the command, we call the method and it knows on its own what command to execute in what class. This makes it very easy to add more commands, makes the code decopled 
and way easier to figure out if there is an error with the logic of one of the commands.

Factory Pattern:

We use the factory pattern when we create the commands. Because all the commands we want to implement are manipulating the stock exchange we have abstracted these classes to improve readability and maintainability.
We take the parameters we need for these classes from the abstract class which makes it way easier.




## Evaluation

<!--
Discuss the stability of your implementation. What works well? Are there any bugs? Is everything tested properly? Are there still features that have not been implemented? Also, if you had the time, what improvements would you make to your implementation? Are there things which you would have done completely differently? Try to aim for at least 250 words.

-->
We are very pleased with the way our implementation of this assignment works. The functionality works well, we managed to update successfully both the traders application and the stock application whenever an order is resolved. We think we have decoupled the code nicely when it comes to the commands.
We have an abstract class for all the commands that we have and all the commands that we could want to implement in the future. This abstract class makes adding and registering new commands incredibly easy.
In our testing we have not encountered any bugs. We tested each class for the local functionality, and in order to test the overall program we just can just run the program and look for the output. If we had more time, we would probably work more on how the id is generated for each client handler
and how we send this id. The way we do it know is by incrementing the id by 1 for each new client handler. While this approach makes sure that we never have the same id twice, it is not a very secure id. If we had more time, we would also try
to send the id in a different way. The way we do it now is by attaching it to the Json string and then taking it our before deserializing the json because otherwise the code would break. Other than this, there are no major changes we would make to our implemenatation.
We made use of design patterns, abstract classes, decoupling and interfaces as much as we could to make a good design for our program.
## Extras

<!--
If you implemented any extras, you can list/mention them here.
-->

___


<!-- Below you can find some sections that you would normally put in a README, but we decided to leave out (either because it is not very relevant, or because it is covered by one of the added sections) -->

<!-- ## Usage -->
<!-- Use this space to show useful examples of how a project can be used. Additional screenshots, code examples and demos work well in this space. You may also link to more resources. -->

<!-- ## Roadmap -->
<!-- Use this space to show your plans for future additions -->

<!-- ## Contributing -->
<!-- You can use this section to indicate how people can contribute to the project -->

<!-- ## License -->
<!-- You can add here whether the project is distributed under any license -->


<!-- ## Contact -->
<!-- If you want to provide some contact details, this is the place to do it -->

<!-- ## Acknowledgements  -->
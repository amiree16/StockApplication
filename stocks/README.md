<br />
<p align="center">
  <h1 align="center">Stock Market Simulation</h1>

  <p align="center">
    < add a very short description here (1 sentence)>
smdbgdsj
  </p>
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
Only you need to do to run our application is to start the main for both applications, but make sure that you start the stock application first.
-->

## Modules

<!--
Describe each module in the project, what their purpose is and how they are used in your program. Try to aim for at least 100 words per module.

Command module:

The command module implements the Command Pattern. We use this pattern in our code to make it easier to add more commands if we wish to in our application. 
The pattern works by having an interface with an "execute" method that executes any command we would create. We map a key word with a class that implements the logic behind the command and the "execute" interface. 
This way, we can execute any command using a single method which makes it very easy to maintain, the readability of the program.

Message Queue module:

The message queue module is used to implement the queue that we are going to use in this assignment. We implement a queue that is thread safe which means that it is impossible
for multiple threads to access it at the same time. We also implement a producer and consumer which are two classes that are able to add elements to the queue, respectively to take elements from the queue.
One of the most important classes of this module is the HandleCommand class which handles when a command is put in the queue by breaking it down in parameters and passing it to the command module.
-->

Networking module:

The networking module is created to have the behaviour of a library. Just like the command module, it does not have any dependency to other modules. We use the networking
to create a basic implementation of a server which interacts with different users that connect to it. Whenever a new user connects to the server we create a client and a client handler.
The client is used to handle the user and the client handler is used to handle the server. The reason for this is that the server and user are not allowed to communicate directly with one another for security reasons.


## Design

<!--
List all the design patterns you used in your program. For every pattern, describe the following:
- Where it is used in your application.
- What benefit it provides in your application. Try to be specific here. For example, don't just mention a pattern improves maintainability, but explain in what way it does so.
-->

## Evaluation

<!--
Discuss the stability of your implementation. What works well? Are there any bugs? Is everything tested properly? Are there still features that have not been implemented? Also, if you had the time, what improvements would you make to your implementation? Are there things which you would have done completely differently? Try to aim for at least 250 words.
-->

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
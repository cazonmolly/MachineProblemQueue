

Castillo, Zeus Noah G. 
C2B

# Laboratory Exercise: Technical Support Ticketing System
This project is a basic command-line technical support ticketing system developed in Java. It showcases the use of a Queue data structure to organize and process support tickets in a First-In, First-Out (FIFO) manner, ensuring that user concerns are addressed in the order they were received.

## Objective
The goal of this application is to simulate a basic help desk system where:
- A user can submit a support ticket with their name and a description of the issue.
- Submitted tickets are added to a queue.
- A support agent processes the tickets in the order they were received.
- The system displays the status of the queue before and after processing.

## How It Works

### The system consists of two main classes:

- **Ticket.java:** This class acts as a blueprint for a single support ticket. Each Ticket object stores a unique ticketID, the userName of the person who submitted it, and the issueDescription. The ticketID is assigned automatically and sequentially.

- **SupportSystem.java:** This is the main application class that contains the main method. It handles the user interaction, creates Ticket objects based on user input, adds them to a Queue, and simulates the ticket resolution process.

## How to Compile and Run

1. Clone or Download: Get the Ticket.java and SupportSystem.java files and place them in the same directory.
2. Open a Terminal: Navigate to the directory where you saved the files.
3. Compile the Code: Run the Java compiler to compile both .java files into .class files.
4. Run the Application: Execute the compiled code.

## Expected Output
![MachineProblemQueueScreenshot.png](MachineProblemQueueScreenshot.png)
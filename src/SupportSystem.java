import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;

public class SupportSystem {

    public static void main(String[] args) {
        Queue<Ticket> ticketQueue = new LinkedList<>();
        Scanner scanner = new Scanner(System.in);
        System.out.println("Welcome to the IT Support Ticketing System!");
        System.out.println(); // for spacing
        System.out.println("--- Enter Ticket Details ---");
        for (int i = 1; i <= 3; i++) {
            System.out.println("Please enter details for ticket " + i + " of 3.");

            System.out.print("Enter your name: ");
            String name = scanner.nextLine();

            System.out.print("Describe your issue: ");
            String issue = scanner.nextLine();
            System.out.println(); // for spacing
            ticketQueue.add(new Ticket(name, issue));
        }

        System.out.println("----------------------------------------");
        System.out.println("All tickets have been logged.");
        System.out.println("There are " + ticketQueue.size() + " tickets waiting in the queue.");
        System.out.println("----------------------------------------");
        System.out.println();
        System.out.println("--- Processing Tickets ---");
        for (int i = 0; i < 2; i++) {
            Ticket currentTicket = ticketQueue.peek();
            System.out.println("Resolving: " + currentTicket);
            ticketQueue.poll();
        }

        System.out.println("----------------------------------------");
        System.out.println(); // for spacing

        System.out.println("All done for now.");
        System.out.println("Remaining tickets in queue: " + ticketQueue);

        scanner.close();
    }
}
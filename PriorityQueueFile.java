import java.util.Iterator;
import java.util.PriorityQueue;
import java.util.Scanner;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

// ! Class representing an Autopsy; defines Comparable to order priority by deadline.
class Autopsy implements Comparable<Autopsy> {
    private int autopsyId;
    private LocalDateTime deadline;

    // ? Formatter to parse and format the deadline easily.
    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");

    public Autopsy(int autopsyId, String deadlineStr) {
        this.autopsyId = autopsyId;
        this.deadline = LocalDateTime.parse(deadlineStr, FORMATTER);
    }

    public int getAutopsyId() {
        return autopsyId;
    }

    public LocalDateTime getDeadline() {
        return deadline;
    }

    // ? Defines priority based on the deadline date and time.
    @Override
    public int compareTo(Autopsy other) {
        return this.deadline.compareTo(other.deadline);
    }

    @Override
    public String toString() {
        return "ID: " + autopsyId + " (Deadline: " + deadline.format(FORMATTER) + ")";
    }
}

public class PriorityQueueFile {

    // ? Interactive menu to manage the priority queue.
    public static void runMenu(Scanner scanner, PriorityQueue<Autopsy> pq) {

        int option = -1;

        do {
            System.out.println("╻ ╻┏━┓┏━╸┏━╸┏┓╻╺┳╸   ┏━┓╻ ╻╺┳╸┏━┓┏━┓┏━┓╻┏━╸┏━┓\n" + //
                    "┃ ┃┣┳┛┃╺┓┣╸ ┃┗┫ ┃    ┣━┫┃ ┃ ┃ ┃ ┃┣━┛┗━┓┃┣╸ ┗━┓\n" + //
                    "┗━┛╹┗╸┗━┛┗━╸╹ ╹ ╹    ╹ ╹┗━┛ ╹ ┗━┛╹  ┗━┛╹┗━╸┗━┛");

            System.out.println("1. Add Urgency");
            System.out.println("2. Remove Urgency");
            System.out.println("3. View Next Urgency");
            System.out.println("4. Complete Next Urgency");
            System.out.println("5. Show All Urgencies");
            System.out.println("6. Back");
            System.out.println("Enter an option:");

            if (scanner.hasNextInt()) {
                option = scanner.nextInt();
                scanner.nextLine();
            } else {
                System.out.println("ERROR: Please enter an integer.");
                scanner.next();
                continue;
            }

            switch (option) {

                case 1:
                    addUrgency(scanner, pq);
                    break;

                case 2:
                    removeUrgency(scanner, pq);
                    break;

                case 3:
                    viewNextUrgency(scanner, pq);
                    break;

                case 4:
                    completeNextUrgency(scanner, pq);
                    break;

                case 5:
                    showAllUrgencies(pq);
                    break;

                case 6:
                    System.out.println("Returning to main menu...");
                    break;

                default:
                    System.out.println("Invalid option.");
            }
        } while (option != 6);
    }

    // ! Method to add a new autopsy.
    // ? Checks that there are no duplicate IDs.
    public static void addUrgency(Scanner scanner, PriorityQueue<Autopsy> pq) {

        int autopsyId = -1;
        String dateStr, timeStr;
        boolean validId = false;

        while (!validId) {
            System.out.print("Enter the Autopsy ID: ");
            if (scanner.hasNextInt()) {
                int tempId = scanner.nextInt();
                scanner.nextLine();

                // ? Check if the ID already exists in the queue.
                boolean duplicateId = false;
                for (Autopsy a : pq) {
                    if (a.getAutopsyId() == tempId) {
                        duplicateId = true;
                        break;
                    }
                }

                if (duplicateId) {
                    System.out.println("ERROR: An autopsy with that ID is already registered.");
                } else {
                    autopsyId = tempId;
                    validId = true;
                }

            } else {
                System.out.println("ERROR: ID must be an integer!");
                scanner.next();
            }
        }

        System.out.println("Enter the deadline date (YYYY-MM-DD): ");
        dateStr = scanner.next();

        System.out.print("Enter the deadline military time (HH:mm): ");
        timeStr = scanner.next();

        String fullDeadline = dateStr + " " + timeStr;

        Autopsy newAutopsy = new Autopsy(autopsyId, fullDeadline);
        pq.add(newAutopsy); // ? Adds the element while preserving priority order.

        System.out.println("Autopsy added SUCCESSFULLY.");
    }

    // ? Uses a priority queue iterator to find and remove elements.
    public static void removeUrgency(Scanner scanner, PriorityQueue<Autopsy> pq) {
        System.out.print("Enter the Autopsy ID to REMOVE: ");
        int idToRemove = scanner.nextInt();

        boolean found = false;

        // ? Priority queue iterator.
        Iterator<Autopsy> iterator = pq.iterator();

        // ? Iterate through elements one by one.
        while (iterator.hasNext()) {
            Autopsy currentAutopsy = iterator.next();

            if (currentAutopsy.getAutopsyId() == idToRemove) {
                iterator.remove();
                found = true;
                break;
            }
        }

        if (found) {
            System.out.println("Autopsy with ID " + idToRemove + " removed successfully!");
        } else {
            System.out.println("No autopsy found with ID " + idToRemove);
        }
    }

    // ! Method that displays the highest-priority element.
    public static void viewNextUrgency(Scanner scanner, PriorityQueue<Autopsy> pq) {

        System.out.println("The next autopsy is: " + pq.peek());
    }

    // ! Method that removes and returns the highest-priority element using .poll().
    public static void completeNextUrgency(Scanner scanner, PriorityQueue<Autopsy> pq) {

        System.out.println("Completed autopsy: " + pq.poll());
    }

    // ! Method that displays all elements ordered by priority level.
    public static void showAllUrgencies(PriorityQueue<Autopsy> pq) {
        if (pq.isEmpty()) {
            System.out.println("The priority queue is empty.");
            return;
        }

        // ? Copy of the queue so the original is not modified.
        PriorityQueue<Autopsy> auxPq = new PriorityQueue<>(pq);

        System.out.println("--- LIST OF URGENCIES (ORDERED BY PRIORITY) ---");
        while (!auxPq.isEmpty()) {
            System.out.println(auxPq.poll());
        }
        System.out.println("-----------------------------------------------");
    }
}
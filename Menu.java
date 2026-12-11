import java.util.HashMap;
import java.util.InputMismatchException;
import java.util.PriorityQueue;
import java.util.Scanner;

public class Menu {
    public static void main(String[] args) {

        System.out.println(
                " _________  ________  ________  ___  ________  ________           _____ ______   ________  ________  ________  ___  ___  _______      \n"
                        + //
                        "|\\___   ___\\\\   __  \\|\\   __  \\|\\  \\|\\   __  \\|\\   ___  \\        |\\   _ \\  _   \\|\\   __  \\|\\   __  \\|\\   ____\\|\\  \\|\\  \\|\\  ___ \\     \n"
                        + //
                        "\\|___ \\  \\_\\ \\  \\|\\  \\ \\  \\|\\  \\ \\  \\ \\  \\|\\  \\ \\  \\\\ \\  \\       \\ \\  \\\\\\__\\ \\  \\ \\  \\|\\  \\ \\  \\|\\  \\ \\  \\___|\\ \\  \\\\\\  \\ \\   __/|    \n"
                        + //
                        "     \\ \\  \\ \\ \\  \\\\\\  \\ \\   _  _\\ \\  \\ \\  \\\\\\  \\ \\  \\\\ \\  \\       \\ \\  \\\\|__| \\  \\ \\  \\\\\\  \\ \\   _  _\\ \\  \\  __\\ \\  \\\\\\  \\ \\  \\_|/__  \n"
                        + //
                        "      \\ \\  \\ \\ \\  \\\\\\  \\ \\  \\\\  \\\\ \\  \\ \\  \\\\\\  \\ \\  \\\\ \\  \\       \\ \\  \\    \\ \\  \\ \\  \\\\\\  \\ \\  \\\\  \\\\ \\  \\|\\  \\ \\  \\\\\\  \\ \\  \\_|\\ \\ \n"
                        + //
                        "       \\ \\__\\ \\ \\_______\\ \\__\\\\ _\\\\ \\__\\ \\_______\\ \\__\\\\ \\__\\       \\ \\__\\    \\ \\__\\ \\_______\\ \\__\\\\ _\\\\ \\_______\\ \\_______\\ \\_______\\\n"
                        + //
                        "        \\|__|  \\|_______|\\|__|\\|__|\\|__|\\|_______|\\|__| \\|__|        \\|__|     \\|__|\\|_______|\\|__|\\|__|\\|_______|\\|_______|\\|_______|\n"
                        + //
                        "                                                                                                                                      \n"
                        + //
                        "                                                                                                                                      \n"
                        + //
                        "                                                                                                                                      ");
        System.out.println("WELCOME TO THE ALONSO MORGUE MANAGEMENT SYSTEM!");

        try {
            for (int i = 0; i < 3; i++) {
                Thread.sleep(1000);
                System.out.println(".");
            }
        } catch (InterruptedException e) {
            System.out.println("The process was interrupted.");
        }

        // ! INITIALIZATION OF MAIN DATA STRUCTURES
        // ? PRIORITY QUEUE - To manage urgencies.
        PriorityQueue<Autopsy> pq = new PriorityQueue<Autopsy>();
        pq.add(new Autopsy(11, "2026-09-25 10:00"));
        pq.add(new Autopsy(12, "2026-09-24 08:00"));
        pq.add(new Autopsy(2, "2026-09-26 12:00"));

        // ? HASHMAP - To manage reports.
        HashMap<String, String> reports = new HashMap<String, String>();
        reports.put("001", "Traffic Accident");
        reports.put("002", "Fall");
        reports.put("003", "Drowning");
        reports.put("004", "Poisoning");

        // ? BINARY TREE - To manage employees.
        BinaryTree.root = BinaryTree.insert(BinaryTree.root, new Node("Axel", "Manager", 2));
        BinaryTree.root = BinaryTree.insert(BinaryTree.root, new Node("Pablo", "Analyst", 1));
        BinaryTree.root = BinaryTree.insert(BinaryTree.root, new Node("Eduardo", "Director", 3));
        BinaryTree.root = BinaryTree.insert(BinaryTree.root, new Node("Diego", "Manager", 4));
        BinaryTree.root = BinaryTree.insert(BinaryTree.root, new Node("Daniel", "Analyst", 5));
        BinaryTree.root = BinaryTree.insert(BinaryTree.root, new Node("David", "Director", 6));

        Scanner scanner = new Scanner(System.in);

        int option = -1;

        // ? Do-while loop that displays the main menu.
        do {
            System.out.println("--- ALONSO MORGUE ---");
            System.out.println("1. Manage Urgent Autopsies");
            System.out.println("2. Manage Employee Org Chart");
            System.out.println("3. Report Management");
            System.out.println("4. Task Manager");
            System.out.println("5. Exit Program");
            System.out.print("Enter an option: ");

            try {
                option = scanner.nextInt();
                scanner.nextLine();

                switch (option) {

                    case 1:
                        // ! Use the priority queue.
                        PriorityQueueFile.runMenu(scanner, pq);
                        break;

                    case 2:
                        // ! Use the binary tree.
                        BinaryTree.runMenu(scanner);
                        break;

                    case 3:
                        // ! Use the hash table.
                        Hash.runMenu(scanner, reports);
                        break;

                    case 4:
                        // ! Use recursion with divide and conquer.
                        RecurssionDC.runMenu(scanner);
                        break;

                    case 5:
                        // ! Exit the program.
                        try {
                            for (int i = 0; i < 3; i++) {
                                Thread.sleep(1000);
                                System.out.println(".");
                            }
                        } catch (InterruptedException e) {
                            System.out.println("The process was interrupted.");
                        }

                        System.out.println("The program has ended.");
                        break;

                    default:
                        System.out.println("Invalid option.");
                }
            } catch (InputMismatchException e) {
                System.out.println("ERROR: Enter integers only.");
                scanner.nextLine();
            }
        } while (option != 5);
        scanner.close();
    }
}
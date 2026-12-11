import java.util.Scanner;

public class RecurssionDC {

    // ! Submenu for the task division and working hours section.
    public static void runMenu(Scanner scanner) {

        int option = -1;

        do {
            System.out.println("╺┳╸┏━┓┏━┓╻┏    ┏┳┓┏━┓┏┓╻┏━┓┏━╸┏━╸┏━┓\n" + //
                    " ┃ ┣━┫┗━┓┣┻┓   ┃┃┃┣━┫┃┗┫┣━┫┃╺┓┣╸ ┣┳┛\n" + //
                    " ╹ ╹ ╹┗━┛╹ ╹   ╹ ╹╹ ╹╹ ╹╹ ╹┗━┛┗━╸╹┗╸");

            System.out.println("1. Divide Working Hours");
            System.out.println("2. Back");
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
                    divideHours(scanner);
                    break;

                case 2:
                    System.out.println("Returning to main menu...");
                    break;

                default:
                    System.out.println("Invalid option.");
            }
        } while (option != 2);
    }

    // ! Recursive method to count employees in the binary tree.
    public static int countEmployees(Node node) {

        // ? Base case: if the node is null, return 0 employees.
        if (node == null) {
            return 0;
        }

        // ! DIVIDE AND CONQUER: count in the left and right subtrees.
        int leftEmployees = countEmployees(node.left);
        int rightEmployees = countEmployees(node.right);

        // ? Returns 1 (current node) plus the sum of employees from both subtrees.
        return 1 + leftEmployees + rightEmployees;
    }

    // ! Method to calculate and evenly distribute working hours among employees in
    // the tree.
    public static void divideHours(Scanner scanner) {

        System.out.println("=== WORKING HOURS DISTRIBUTION ===");

        // ? Queries the tree to get the total number of employees.
        int totalEmployees = countEmployees(BinaryTree.root);

        if (totalEmployees == 0) {
            System.out.println("ERROR: There are no employees in the tree!");
            return;
        }

        System.out.println("The tree consists of: " + totalEmployees + " employees.");
        System.out.println("Enter the total hours needed to finish the task: ");

        double totalHours = 0;
        try {
            totalHours = scanner.nextDouble();
            scanner.nextLine();
        } catch (Exception e) {
            System.out.println("ERROR: Enter a valid numeric value.");
            scanner.nextLine();
            return;
        }

        if (totalHours <= 0) {
            System.out.println("ERROR: Hours cannot be 0 or negative!");
            return;
        }

        // ? Operation that divides the hours among employees.
        double hoursPerEmployee = totalHours / totalEmployees;

        System.out.println("| --------------- HOURS DIVISION --------------- |");
        System.out.println("Total Task Hours: " + totalHours);
        System.out.println("Total Employees: " + totalEmployees);
        System.out.println("Each employee gets: " + hoursPerEmployee + " hours of work.");
        System.out.println("------------------------------------------------");
    }
}
import java.util.HashMap;
import java.util.Scanner;

public class Hash {
    public static void runMenu(Scanner scanner, HashMap<String, String> reports) {

        // ! Submenu to manage morgue reports using a HashMap.
        int option = -1;

        do {
            System.out.println("┏━┓┏━╸┏━┓┏━┓┏━┓╺┳╸   ┏┳┓┏━┓┏┓╻┏━┓┏━╸┏━╸┏┳┓┏━╸┏┓╻╺┳╸\n" + //
                    "┣┳┛┣╸ ┣━┛┃ ┃┣┳┛ ┃    ┃┃┃┣━┫┃┗┫┣━┫┃╺┓┣╸ ┃┃┃┣╸ ┃┗┫ ┃ \n" + //
                    "╹┗╸┗━╸╹  ┗━┛╹┗╸ ╹    ╹ ╹╹ ╹╹ ╹╹ ╹┗━┛┗━╸╹ ╹┗━╸╹ ╹ ╹ ");

            System.out.println("1. Add Report");
            System.out.println("2. View Report");
            System.out.println("3. Delete Report");
            System.out.println("4. Back");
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
                    addReport(scanner, reports);
                    break;

                case 2:
                    viewReport(scanner, reports);
                    break;

                case 3:
                    deleteReport(scanner, reports);
                    break;

                case 4:
                    System.out.println("Returning to main menu...");
                    break;

                default:
                    System.out.println("Invalid option.");
            }
        } while (option != 4);
    }

    // ! Method to add a new report to the HashMap.
    public static void addReport(Scanner scanner, HashMap<String, String> reports) {

        String newId;
        String newTitle;

        System.out.println("Enter the Report ID to Add:");
        newId = scanner.next();
        scanner.nextLine();

        // ? Validates if the ID already exists to prevent overwriting.
        if (reports.containsKey(newId)) {
            System.out.println("ERROR: A report with that ID already exists.");
            return;
        }

        System.out.println("Enter the TITLE of the Report to Add:");
        newTitle = scanner.nextLine();

        reports.put(newId, newTitle);
        System.out.println("Report added SUCCESSFULLY.");
    }

    // ! Method to view a report inside the HashMap.
    public static void viewReport(Scanner scanner, HashMap<String, String> reports) {

        System.out.println("Enter the Report ID: ");
        String reportId = scanner.next();
        scanner.nextLine();

        // ? Checks if the key exists and retrieves its associated value.
        if (reports.containsKey(reportId)) {
            String title = reports.get(reportId);
            System.out.println("Element found SUCCESSFULLY.");
            System.out.println("ID: " + reportId + " | Title: " + title);
        } else {
            System.out.println("No report found with ID: " + reportId);
        }
    }

    // ! Method to delete an existing report by looking up its key (ID).
    public static void deleteReport(Scanner scanner, HashMap<String, String> reports) {

        System.out.println("Enter the Report ID to DELETE:");
        String idToDelete = scanner.next();
        scanner.nextLine();

        String deletedTitle = reports.remove(idToDelete);

        if (deletedTitle != null) {
            System.out.println("Element deleted SUCCESSFULLY.");
        } else {
            System.out.println("No report found with ID: " + idToDelete);
        }
    }
}
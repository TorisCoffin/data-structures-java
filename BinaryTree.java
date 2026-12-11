import java.util.InputMismatchException;
import java.util.Scanner;

// ! Class representing a node inside the tree.
class Node {
    String name;
    String role;
    int id;

    Node left;
    Node right;

    // ? Constructor to initialize employee data.
    Node(String name, String role, int id) {
        this.name = name;
        this.role = role;
        this.id = id;
    }
}

public class BinaryTree {

    // ? Interactive menu for managing the tree.
    public static void runMenu(Scanner scanner) {

        int option = -1;

        do {
            System.out.println("┏━╸┏┳┓┏━┓╻  ┏━┓╻ ╻┏━╸┏━╸   ┏━┓┏━┓┏━╸┏━┓┏┓╻╻╺━┓┏━┓╺┳╸╻┏━┓┏┓╻   ┏━╸╻ ╻┏━┓┏━┓╺┳╸\n" + //
                    "┣╸ ┃┃┃┣━┛┃  ┃ ┃┗┳┛┣╸ ┣╸    ┃ ┃┣┳┛┃╺┓┣━┫┃┗┫┃┏━┛┣━┫ ┃ ┃┃ ┃┃┗┫   ┃  ┣━┫┣━┫┣┳┛ ┃ \n" + //
                    "┗━╸╹ ╹╹  ┗━╸┗━┛ ╹ ┗━╸┗━╸   ┗━┛╹┗╸┗━┛╹ ╹╹ ╹╹┗━╸╹ ╹ ╹ ╹┗━┛╹ ╹   ┗━╸╹ ╹╹ ╹╹┗╸ ╹ ");

            System.out.println("1. Add Employee");
            System.out.println("2. Search Employee");
            System.out.println("3. Delete Employee");
            System.out.println("4. Show Employees");
            System.out.println("5. Back");
            System.out.println("Enter an option:");

            // ? Read and validate menu option input.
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
                    addEmployee(scanner);
                    break;

                case 2:
                    searchEmployee(scanner);
                    break;

                case 3:
                    deleteEmployee(scanner);
                    break;

                case 4:
                    inOrder(root); // ? Prints the entire tree sorted by ID.
                    break;

                case 5:
                    System.out.println("Returning to main menu...");
                    break;

                default:
                    System.out.println("Invalid option.");
            }
        } while (option != 5);
    }

    // ? Root node of the binary tree.
    static Node root = null;

    // ! Add a new node from user input.
    static void addEmployee(Scanner scanner) {

        System.out.println("Name: ");
        String name = scanner.nextLine();

        System.out.println("Role: ");
        String role = scanner.nextLine();

        // ? Input validator (integers only).
        int id = 0;
        while (true) {
            System.out.println("ID (numeric): ");
            try {
                id = scanner.nextInt();
                break;
            } catch (InputMismatchException e) {
                System.out.println("ERROR: Enter integers only.");
                scanner.nextLine();
            }
        }

        Node newNode = new Node(name, role, id);
        root = insert(root, newNode);

        System.out.println("Node added successfully.");
    }

    // ! Insert a node into the binary search tree.
    static Node insert(Node current, Node newNode) {

        // ? Base case: if a null position is reached, place the node there.
        if (current == null) {
            return newNode;
        }

        // ? If the ID is smaller, insert into the left subtree.
        if (newNode.id < current.id) {
            current.left = insert(current.left, newNode);
        } else if (newNode.id > current.id) {
            current.right = insert(current.right, newNode);
        }

        return current;
    }

    // ! Search for an employee node by ID.
    static void searchEmployee(Scanner scanner) {
        int id = 0;
        while (true) {
            System.out.println("Enter the ID to search for: ");
            try {
                id = scanner.nextInt();
                break;
            } catch (InputMismatchException e) {
                System.out.println("ERROR: Enter integers only.");
                scanner.nextLine();
            }
        }

        Node employee = search(root, id);

        if (employee != null) {
            System.out.println("=== NODE FOUND ===");
            System.out.println("ID: " + employee.id);
            System.out.println("Name: " + employee.name);
            System.out.println("Role: " + employee.role);
            System.out.println("==================");
        } else {
            System.out.println("ID not found.");
        }
    }

    // ? Recursive helper to search for an ID in the tree.
    static Node search(Node current, int id) {
        if (current == null || current.id == id) {
            return current;
        }

        if (id < current.id) {
            return search(current.left, id);
        }

        return search(current.right, id);
    }

    // ! Delete a node from the tree by ID.
    static void deleteEmployee(Scanner scanner) {
        int id = 0;
        while (true) {
            System.out.println("Enter the ID to delete: ");
            try {
                id = scanner.nextInt();
                break;
            } catch (InputMismatchException e) {
                System.out.println("ERROR: Enter integers only.");
                scanner.nextLine();
            }
        }

        // ? Verify that the node exists before deleting.
        if (search(root, id) == null) {
            System.out.println("ID not found.");
            return;
        }

        root = deleteNode(root, id);
        System.out.println("Node deleted from the tree.");
    }

    // ? Helper method that deletes a node considering three cases.
    static Node deleteNode(Node current, int id) {
        if (current == null) {
            return null;
        }

        if (id < current.id) {
            current.left = deleteNode(current.left, id);
        } else if (id > current.id) {
            current.right = deleteNode(current.right, id);
        } else {
            // ? Case 1: Node has no children.
            if (current.left == null && current.right == null) {
                return null;
            }

            // ? Case 2a: Node only has a right child.
            if (current.left == null) {
                return current.right;
            }

            // ? Case 2b: Node only has a left child.
            if (current.right == null) {
                return current.left;
            }

            // ? Case 3: Node has two children (find smallest in right subtree).
            Node smallest = current.right;
            while (smallest.left != null) {
                smallest = smallest.left;
            }

            current.name = smallest.name;
            current.role = smallest.role;
            current.id = smallest.id;

            current.right = deleteNode(current.right, smallest.id);
        }

        return current;
    }

    // ! In-order traversal of the tree.
    static void inOrder(Node node) {
        if (node != null) {
            inOrder(node.left);
            System.out.println("ID: " + node.id + " | Name: " + node.name + " (" + node.role + ")");
            inOrder(node.right);
        }
    }
}

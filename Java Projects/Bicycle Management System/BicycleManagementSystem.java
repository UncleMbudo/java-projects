import java.util.Scanner;

public class BicycleManagementSystem {
    static String[][] bicycles = new String[100][4]; // name, make, type, availability
    static String[][] users = new String[50][4]; // name, ID, borrowed1, borrowed2
    static int bicycleCount = 0;
    static int userCount = 0;

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n1. Add Bicycle");
            System.out.println("2. View All Bicycles");
            System.out.println("3. Borrow Bicycle");
            System.out.println("4. Return Bicycle");
            System.out.println("5. View Borrowed Bicycles");
            System.out.println("6. Search Bicycle");
            System.out.println("7. Exit");
            System.out.print("Enter your choice: ");
            choice = input.nextInt();
            input.nextLine(); // consume newline

            switch (choice) {
                case 1 -> addBicycle(input);
                case 2 -> viewBicycles();
                case 3 -> borrowBicycle(input);
                case 4 -> returnBicycle(input);
                case 5 -> viewBorrowedBicycles();
                case 6 -> searchBicycle(input);
                case 7 -> System.out.println("Exiting...");
                default -> System.out.println("Invalid choice.");
            }
        } while (choice != 7);

        input.close();
    }

    public static void addBicycle(Scanner input) {
        System.out.print("Enter bicycle name: ");
        String name = input.nextLine();
        System.out.print("Enter make: ");
        String make = input.nextLine();
        System.out.print("Enter type: ");
        String type = input.nextLine();

        bicycles[bicycleCount][0] = name;
        bicycles[bicycleCount][1] = make;
        bicycles[bicycleCount][2] = type;
        bicycles[bicycleCount][3] = "Available";
        bicycleCount++;
        System.out.println("Bicycle added successfully.");
    }

    public static void viewBicycles() {
        if (bicycleCount == 0) {
            System.out.println("No bicycles available.");
            return;
        }

        System.out.println("\nAll Bicycles:");
        for (int i = 0; i < bicycleCount; i++) {
            System.out.printf("%d. Name: %s | Make: %s | Type: %s | Status: %s%n",
                    i + 1, bicycles[i][0], bicycles[i][1], bicycles[i][2], bicycles[i][3]);
        }
    }

    public static void borrowBicycle(Scanner input) {
        System.out.print("Enter user name: ");
        String name = input.nextLine();
        System.out.print("Enter user ID: ");
        String id = input.nextLine();

        int userIndex = findUser(id);
        if (userIndex == -1) {
            users[userCount][0] = name;
            users[userCount][1] = id;
            users[userCount][2] = null;
            users[userCount][3] = null;
            userIndex = userCount++;
        }

        int borrowed = 0;
        if (users[userIndex][2] != null) borrowed++;
        if (users[userIndex][3] != null) borrowed++;

        if (borrowed >= 2) {
            System.out.println("You have already borrowed 2 bicycles.");
            return;
        }

        viewBicycles();
        System.out.print("Enter the number of the bicycle to borrow: ");
        int bIndex = input.nextInt() - 1;
        input.nextLine(); // consume newline

        if (bIndex < 0 || bIndex >= bicycleCount || !bicycles[bIndex][3].equals("Available")) {
            System.out.println("Invalid bicycle selection.");
            return;
        }

        bicycles[bIndex][3] = "Borrowed";
        if (users[userIndex][2] == null)
            users[userIndex][2] = bicycles[bIndex][0];
        else
            users[userIndex][3] = bicycles[bIndex][0];

        System.out.println("Bicycle borrowed successfully.");
    }

    public static void returnBicycle(Scanner input) {
        System.out.print("Enter user ID: ");
        String id = input.nextLine();
        int userIndex = findUser(id);

        if (userIndex == -1) {
            System.out.println("User not found.");
            return;
        }

        System.out.println("Borrowed Bicycles:");
        for (int i = 2; i <= 3; i++) {
            if (users[userIndex][i] != null)
                System.out.println((i - 1) + ". " + users[userIndex][i]);
        }

        System.out.print("Enter the number of the bicycle to return: ");
        int choice = input.nextInt();
        input.nextLine();

        if (choice < 1 || choice > 2 || users[userIndex][choice + 1] == null) {
            System.out.println("Invalid choice.");
            return;
        }

        String bikeName = users[userIndex][choice + 1];
        for (int i = 0; i < bicycleCount; i++) {
            if (bicycles[i][0].equals(bikeName)) {
                bicycles[i][3] = "Available";
                break;
            }
        }

        users[userIndex][choice + 1] = null;
        System.out.println("Bicycle returned successfully.");
    }

    public static void viewBorrowedBicycles() {
        System.out.println("Borrowed Bicycles:");
        for (int i = 0; i < userCount; i++) {
            if (users[i][2] != null || users[i][3] != null) {
                System.out.printf("User: %s (%s) - ", users[i][0], users[i][1]);
                System.out.print("Bicycles: ");
                if (users[i][2] != null) System.out.print(users[i][2]);
                if (users[i][3] != null) System.out.print(", " + users[i][3]);
                System.out.println();
            }
        }
    }

    public static void searchBicycle(Scanner input) {
        System.out.print("Enter bicycle name to search: ");
        String search = input.nextLine();
        boolean found = false;

        for (int i = 0; i < bicycleCount; i++) {
            if (bicycles[i][0].equalsIgnoreCase(search)) {
                System.out.printf("Found: Name: %s | Make: %s | Type: %s | Status: %s%n",
                        bicycles[i][0], bicycles[i][1], bicycles[i][2], bicycles[i][3]);
                found = true;
            }
        }

        if (!found) {
            System.out.println("Bicycle not found.");
        }
    }

    public static int findUser(String id) {
        for (int i = 0; i < userCount; i++) {
            if (users[i][1].equals(id)) return i;
        }
        return -1;
    }
}

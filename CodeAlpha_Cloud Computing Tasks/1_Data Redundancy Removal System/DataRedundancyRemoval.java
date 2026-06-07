import java.util.HashSet;
import java.util.Scanner;

public class DataRedundancyRemoval {

    static HashSet<String> database = new HashSet<>();

    // Validation & insertion
    public static void addData(String data) {
        if (database.contains(data)) {
            System.out.println("❌ Redundant Data Detected. Entry Rejected.");
        } else {
            database.add(data);
            System.out.println("✅ Unique Data Added Successfully.");
        }
    }

    public static void displayDatabase() {
        System.out.println("\nStored Data:");
        for (String d : database) {
            System.out.println(d);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n1. Add Data");
            System.out.println("2. Display Database");
            System.out.println("3. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Enter data: ");
                    String data = sc.nextLine();
                    addData(data);
                    break;

                case 2:
                    displayDatabase();
                    break;

                case 3:
                    System.out.println("System Exited.");
                    break;

                default:
                    System.out.println("Invalid Choice!");
            }
        } while (choice != 3);

        sc.close();
    }
}

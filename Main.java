import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    static Membership[] members = new Membership[20];
    static int count = 0;
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        int choice = 0;
        do {
            try {
                System.out.println("\n1. Register");
                System.out.println("2. Search");
                System.out.println("3. Update");
                System.out.println("4. Display");
                System.out.println("5. Summary");
                System.out.println("6. Exit");
                System.out.print("Choice: ");
                choice = sc.nextInt();
                sc.nextLine();
                switch (choice) {
                    case 1: registerMember(); break;
                    case 2: searchMember(); break;
                    case 3: updateMonths(); break;
                    case 4: displayAll(); break;
                    case 5: showSummary(); break;
                    case 6: System.out.println("Goodbye:)"); break;
                    default: System.out.println("Choose 1 to 6.");
                }
            } catch (InputMismatchException e) {
                System.out.println("Error: enter a number.");
                sc.nextLine();
            } catch (InvalidMembershipException e) {
                System.out.println("Error: " + e.getMessage());
            }
        } while (choice != 6);
    }

    static void registerMember() throws InvalidMembershipException {
        if (count >= 20) throw new InvalidMembershipException("Array is full.");

        System.out.print("Type (1 Basic, 2 Premium): ");
        int type = sc.nextInt();
        sc.nextLine();
        if (type != 1 && type != 2) throw new InvalidMembershipException("Type must be 1 or 2.");

        System.out.print("ID: ");
        String id = sc.nextLine().trim();
        if (findIndex(id) != -1) throw new InvalidMembershipException("Duplicate ID.");

        System.out.print("Name: ");
        String name = sc.nextLine().trim();

        System.out.print("Months: ");
        int months = sc.nextInt();
        sc.nextLine();
        if (months < 1) throw new InvalidMembershipException("Months must be at least 1.");

        System.out.print("Monthly rate: ");
        double rate = sc.nextDouble();
        sc.nextLine();
        if (rate < 0) throw new InvalidMembershipException("Rate cannot be negative.");

        if (type == 1) {
            members[count] = new BasicMembership(id, name, months, rate);
        } else {
            System.out.print("Trainer fee: ");
            double fee = sc.nextDouble();
            sc.nextLine();
            if (fee < 0) throw new InvalidMembershipException("Trainer fee cannot be negative.");
            members[count] = new PremiumMembership(id, name, months, rate, fee);
        }
        count++;
        System.out.println("Registered. Fee: RM" + members[count - 1].calculateFee());
    }

    // Returns the position of the member, or -1 if not found
    static int findIndex(String id) {
        for (int i = 0; i < count; i++) {
            if (members[i].getMemberID().equals(id)) {
                return i;
            }
        }
        return -1;
    }

    // Menu option 2: Search by ID
    static void searchMember() {
        System.out.print("Enter member ID: ");
        String id = sc.nextLine().trim();
        int index = findIndex(id);

        if (index == -1) {
            System.out.println("Member not found.");
        } else {
            members[index].displayInfo();
        }
    }

    // Menu option 3: Update months
    static void updateMonths() throws InvalidMembershipException {
        System.out.print("Enter member ID: ");
        String id = sc.nextLine().trim();
        int index = findIndex(id);

        if (index == -1) {
            System.out.println("Member not found.");
            return;
        }

        System.out.print("Enter new number of months: ");
        int newMonths = sc.nextInt();
        sc.nextLine();

        // Check before changing, so the old value is kept on error
        if (newMonths < 1) {
            throw new InvalidMembershipException("Months must be at least 1.");
        }

        members[index].setMonths(newMonths);
        System.out.printf("Months updated. New fee: RM%.2f%n",
                members[index].calculateFee());
    }

    // Menu option 4: Display all (polymorphism)
    static void displayAll() {
        if (count == 0) {
            System.out.println("No members registered yet.");
            return;
        }

        for (int i = 0; i < count; i++) {
            // Java runs the Basic or Premium version of displayInfo()
            members[i].displayInfo();
            System.out.println("--------------------");
        }
    }

    // Menu option 5: Summary
    static void showSummary() {
        if (count == 0) {
            System.out.println("No members registered yet.");
            return;
        }

        double totalRevenue = 0;
        Membership highest = members[0];

        for (int i = 0; i < count; i++) {
            totalRevenue += members[i].calculateFee();

            if (members[i].calculateFee() > highest.calculateFee()) {
                highest = members[i];
            }
        }

        System.out.printf("Total revenue: RM%.2f%n", totalRevenue);
        System.out.println("Member with the highest fee:");
        highest.displayInfo();
    }
}

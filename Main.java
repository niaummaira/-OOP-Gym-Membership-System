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
                System.out.print("\n1.Register 2.Search 3.Update 4.Display 5.Summary 6.Exit\nChoice: ");
                choice = sc.nextInt();
                sc.nextLine();
                switch (choice) {
                    case 1: registerMember(); break;
                    case 2: searchMember(); break;
                    case 3: updateMonths(); break;
                    case 4: displayAll(); break;
                    case 5: showSummary(); break;
                    case 6: System.out.println("Goodbye!"); break;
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
}

import java.util.NoSuchElementException;
import java.util.Scanner;

// MAIN CLASS
public class Main {
    static Scanner sc = new Scanner(System.in);

    // reads one line; exits cleanly if input has ended
    static String readLine() {
        try {
            return sc.nextLine();
        } catch (NoSuchElementException e) {
            System.out.println("\nNo more input. Exiting.");
            System.exit(0);
            return null;
        }
    }

    // safe number input: typing letters will not crash the program
    static int readInt(String prompt) {
        System.out.print(prompt);
        try {
            return Integer.parseInt(readLine().trim());
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    static Bike findById(Bike[] bikes, String id) {
        for (Bike b : bikes) {
            if (b.getId().equalsIgnoreCase(id)) return b;
        }
        return null;
    }

    static void viewBikes(Bike[] bikes) {
        System.out.println("\n--- Bike List ---");
        System.out.printf("%-6s %-30s %-12s  %s%n", "ID", "Name", "Rate", "Status");
        for (Bike b : bikes) {
            b.displayInfo();
        }
    }

    static void rentBike(Bike[] bikes) {
        System.out.print("Enter bike ID: ");
        String id = readLine().trim();
        Bike bike = findById(bikes, id);

        if (bike == null) {
            System.out.println("Unknown bike ID.");
            return;
        }

        if (!bike.isAvailable()) {
            System.out.println(bike.getId() + " is already rented.");
            return;
        }

        int days = readInt("Number of days: ");
        if (days < 1) {
            System.out.println("Invalid number of days.");
            return;
        }

        Rentable r = bike;
        r.rent(days);

        double rentalCost = bike.getDailyRate() * days;
        double extra = bike.getExtraCharge(days);
        double total = bike.calculateFee(days);

        System.out.println("\n--- Rental Summary ---");
        System.out.println("Bike: " + bike.getName());
        System.out.println("Days: " + days);
        System.out.printf("Daily rate: PHP %.2f%n", bike.getDailyRate());
        System.out.printf("%s x %d days: PHP %.2f%n", bike.getName(), days, rentalCost);
        System.out.printf("%s: PHP %.2f%n", bike.getExtraLabel(), extra);
        System.out.printf("TOTAL: PHP %.2f%n", total);
        System.out.println(bike.getId() + " is now Rented.");
    }

    public static void main(String[] args) {
        // array of bikes available for rent
        Bike[] bikes = {
            new MountainBike("BB01", "Trek Marlin 4 Gen 3", 300),
            new MountainBike("BB02", "COGIS GT600 27.5 ", 450),
            new ElectricBike("BB03", "Fiido C11 City", 500),
            new ElectricBike("BB04", "Xiaomi Mi Smart Electric Bike", 699),
            new ElectricBike("BB05", "Everfit Electric Bike", 550)
        };

        int choice;
        do {
            System.out.println("\n[1] View bikes  [4] Rent  [3] Exit");
            choice = readInt("Choose: ");

            switch (choice) {
                case 1 -> viewBikes(bikes);
                case 4 -> rentBike(bikes);
                case 3 -> System.out.println("Goodbye");
                default -> System.out.println("Invalid menu choice.");
            }
        } while (choice != 3);
    }
}

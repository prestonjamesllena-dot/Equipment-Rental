import java.util.Scanner;

// MAIN CLASS
public class Main {
    static Scanner sc = new Scanner(System.in);

 FINAL-SIMPLIFIED-CODES-(Llena-&-Larita)
    //letters won't crash if ever
    static int readInt(String prompt) 
    {
      System.out.print(prompt);
      try 
        {
    // safe number input: typing letters will not crash
    static int readInt(String prompt) {
      
        System.out.print(prompt);
        try {
        main
            return Integer.parseInt(sc.nextLine().trim());
        }   catch (NumberFormatException e) 
                 {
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
        for (Bike b : bikes) {
            b.displayInfo(); 
        }
    }

    static void rentBike(Bike[] bikes) {
        System.out.print("Enter bike ID: ");
        String id = sc.nextLine().trim();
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

        // at least 5 records, both subclasses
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
 FINAL-SIMPLIFIED-CODES-(Llena-&-Larita)
        
        //array to display the bike display
      
        main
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

            switch (choice) 
            {
                case 1: viewBikes(bikes); break;
                case 4: rentBike(bikes); break;
                case 3: System.out.println("Goodbye"); break;
                default: System.out.println("Invalid menu choice.");
            }
 FINAL-SIMPLIFIED-CODES-(Llena-&-Larita)
        } while (choice != 0);
      
        } while (choice != 3);

      
     main
    }

  
  
}

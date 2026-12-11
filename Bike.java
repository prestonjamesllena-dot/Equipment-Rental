public abstract class Bike implements Rentable {

    private final String id;
    private final String name;
    private final double dailyRate;
    private String status;

    public Bike(String id, String name, double dailyRate) {
        this.id = id;
        this.name = name;
        this.dailyRate = dailyRate;
        this.status = "Available";
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public double getDailyRate() { return dailyRate; }
    public String getStatus() { return status; }
    public boolean isAvailable() { return status.equals("Available"); }

    // status checker
    @Override
    public void rent(int days) { status = "Rented"; }

    @Override
    public void returnItem() { status = "Available"; }

    public abstract double getExtraCharge(int days);
    public abstract String getExtraLabel();
    public abstract double calculateFee(int days);

    public void displayInfo() {
        // ID left-aligned in 6 chars, name left-aligned in 30 chars,
        // rate right-aligned in 8 chars, then status
        System.out.printf("%-6s %-30s %8.2f/day  %s%n", id, name, dailyRate, status);
    }
}

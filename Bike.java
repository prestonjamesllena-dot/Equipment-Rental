//the mama class
public abstract class Bike implements Rentable {
  
    private String id;
    private String name;
    private double dailyRate;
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

  //status checker
    public void rent(int days) { status = "Rented"; }
    public void returnItem() { status = "Available"; }
  
    public abstract double getExtraCharge(int days);
    public abstract String getExtraLabel();
    public abstract double calculateFee(int days);

  
    public void displayInfo() {
        System.out.printf("%5s %18s %8.2f/day  %s%n", id, name, dailyRate, status);

      
    }





  
}  

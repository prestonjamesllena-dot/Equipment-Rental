//another subclass
public class ElectricBike extends Bike {
  
    public ElectricBike(String id, String name, double rate) {
        super(id, name, rate);
    }

    // 15% rate fee
    public double getExtraCharge(int days) {
      return getDailyRate() * days * 0.15; 
    
    }

  
    public String getExtraLabel() { return "Charging Fee"; }

    //electric bike only fee
    public double calculateFee(int days) {
        return getDailyRate() * days + getExtraCharge(days);
    }


  
  
}

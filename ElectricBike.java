public class ElectricBike extends Bike {
    public ElectricBike(String id, String name, double rate) {
        super(id, name, rate);
    }
 FINAL-SIMPLIFIED-CODES-(Llena-&-Larita)
  
    // 15% rate fee

    main
    public double getExtraCharge(int days) {
      return getDailyRate() * days * 0.15; 
    }
  
    public String getExtraLabel() { return "Charging Fee"; }
 FINAL-SIMPLIFIED-CODES-(Llena-&-Larita)
  
    //electric bike only fee
   
    main
    public double calculateFee(int days) {
        return getDailyRate() * days + getExtraCharge(days);
    }
}

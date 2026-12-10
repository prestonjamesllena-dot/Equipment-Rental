public class MountainBike extends Bike {
    
    public MountainBike(String id, String name, double rate) {
        super(id, name, rate);
    }

    FINAL-SIMPLIFIED-CODES-(Llena-&-Larita)
    public double getExtraCharge(int days) { return 100.00; } //helmet fee
    public String getExtraLabel() { return "Helmet Fee"; }

    //fee for mountainbike
    public double calculateFee(int days) 
    {
      
    public double getExtraCharge(int days) { return 100.00; } 
    public String getExtraLabel() { return "Helmet fee"; }

    public double calculateFee(int days) {
     main
        return getDailyRate() * days + getExtraCharge(days);
    }

    
}

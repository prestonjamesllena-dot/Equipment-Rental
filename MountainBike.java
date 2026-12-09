public class MountainBike extends Bike {
    
    public MountainBike(String id, String name, double rate) {
        super(id, name, rate);
    }

    public double getExtraCharge(int days) { return 100.00; } //helmet fee
    public String getExtraLabel() { return "Helmet Fee"; }

    //fee for mountainbike
    public double calculateFee(int days) 
    {
        return getDailyRate() * days + getExtraCharge(days);
    }

    
}

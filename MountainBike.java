public class MountainBike extends Bike {
    public MountainBike(String id, String name, double rate) {
        super(id, name, rate);
    }

    public double getExtraCharge(int days) { return 100.00; } // flat helmet fee
    public String getExtraLabel() { return "Helmet fee"; }

    // POLYMORPHISM: mountain bike's own fee
    public double calculateFee(int days) {
        return getDailyRate() * days + getExtraCharge(days);
    }
}

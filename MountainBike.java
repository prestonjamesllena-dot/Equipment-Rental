public class MountainBike extends Bike {

    public MountainBike(String id, String name, double rate) {
        super(id, name, rate);
    }

    @Override
    public double getExtraCharge(int days) { return 100.00; } // helmet fee

    @Override
    public String getExtraLabel() { return "Helmet Fee"; }

    // mountain bike total = rental cost + helmet fee
    @Override
    public double calculateFee(int days) {
        return getDailyRate() * days + getExtraCharge(days);
    }
}

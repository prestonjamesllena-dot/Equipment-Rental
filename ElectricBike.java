public class ElectricBike extends Bike {

    public ElectricBike(String id, String name, double rate) {
        super(id, name, rate);
    }

    // 15% charging fee
    @Override
    public double getExtraCharge(int days) {
        return getDailyRate() * days * 0.15;
    }

    @Override
    public String getExtraLabel() { return "Charging Fee"; }

    // electric bike total = rental cost + charging fee
    @Override
    public double calculateFee(int days) {
        return getDailyRate() * days + getExtraCharge(days);
    }
}

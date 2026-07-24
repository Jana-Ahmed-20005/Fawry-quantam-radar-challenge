public class SpeedRule implements TrafficRule {

    private CarType type;
    private int maxSpeed;
    public SpeedRule(CarType type, int maxSpeed) {
        this.type = type;
        this.maxSpeed = maxSpeed;
    }

    @Override
    public Violation check(Observation observation) {
        if (observation.getCarType() == type &&
                observation.getSpeed() > maxSpeed) {
            return new Violation("speed of " + observation.getSpeed() + " exceeded max allowed " + maxSpeed, 300);
        }
        return null;
    }

    @Override
    public String getRuleName() {
        return "Speed Rule";
    }
}
public interface TrafficRule {
    Violation check(Observation observation);
    String getRuleName();
}
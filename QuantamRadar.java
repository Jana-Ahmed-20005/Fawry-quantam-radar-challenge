import java.util.*;

public class QuantamRadar {
    private List<TrafficRule> rules = new ArrayList<>();
    private List<Fine> fines = new ArrayList<>();
    public void addRule(TrafficRule rule) {
        rules.add(rule);
    }
    public void observeCar(Observation observation) {
        List<Violation> violations = new ArrayList<>();
        for (TrafficRule rule : rules) {
            Violation v = rule.check(observation);
            if (v != null)
                violations.add(v);
        }
        if (!violations.isEmpty()) {
            Fine fine = new Fine(observation.getPlateNumber(), violations);
            fines.add(fine);
            fine.print();
            System.out.println();
        }
    }

    public void getAllPossibleFines() {
        for (Fine fine : fines) {
            System.out.println(fine.getPlateNumber() + " -> " + fine.getTotalAmount() + " EGP");
        }
    }

    public void getViolationStats() {
        Map<String,Integer> map = new HashMap<>();
        for (Fine fine : fines) {
            for (Violation v : fine.getViolations()) {
                map.put(
                        v.getDescription(), map.getOrDefault(v.getDescription(),0)+1);
            }
        }

        for (String key : map.keySet()) {
            System.out.println(key + " : " + map.get(key));
        }
    }
}
public class Main {

    public static void main(String[] args) {

        QuantamRadar radar = new QuantamRadar();

        radar.addRule(new SpeedRule(CarType.Private,80));
        radar.addRule(new SpeedRule(CarType.Truck,60));
        radar.addRule(new SpeedRule(CarType.Bus,60));
        radar.addRule(new SeatbeltRule());

        radar.observeCar(new Observation("ABC1234", CarType.Private,  94, false));

        radar.observeCar(new Observation("TR555", CarType.Truck, 75, true));

        radar.observeCar(new Observation("BS777", CarType.Bus, 65, true));
        
        radar.observeCar(new Observation("AA999",  CarType.Private,  70,  true));

        System.out.println("\nAll Fines");
        radar.getAllPossibleFines();

        System.out.println("\nViolation Statistics");
        radar.getViolationStats();
    }
}
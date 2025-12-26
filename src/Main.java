public class Main {
    public static void main(String[] args) {

        TrafficLightSimulator simulator =
                new TrafficLightSimulator(TrafficLight.RED);

        for (int i = 0; i < 6; i++) {
            System.out.println(simulator);
            simulator.changeColor(simulator.getCurrentLight());
        }
    }
}

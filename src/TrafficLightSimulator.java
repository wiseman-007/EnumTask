public class TrafficLightSimulator {

    // a) stores current light color
    private TrafficLight currentLight;

    // Constructor
    public TrafficLightSimulator(TrafficLight startLight) {
        this.currentLight = startLight;
    }

    // b) switch-based method to change color
    public void changeColor(TrafficLight light) {
        switch (light) {
            case RED:
                currentLight = TrafficLight.GREEN;
                break;
            case GREEN:
                currentLight = TrafficLight.YELLOW;
                break;
            case YELLOW:
                currentLight = TrafficLight.RED;
                break;
        }
    }

    public TrafficLight getCurrentLight() {
        return currentLight;
    }

    // c) nice printing
    @Override
    public String toString() {
        return "Traffic light is currently: " + currentLight;
    }
}

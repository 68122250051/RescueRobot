public class RescueRobot implements Flyable, Drivable, ThermalSensor, Communicable {

    private String id;
    private Battery battery;
    private GPSTracker gps;
    private ThermalCamera thermal;

    public RescueRobot(String id) {
        this.id = id;
        battery = new Battery();
        gps = new GPSTracker();
        thermal = new ThermalCamera();
    }

    public void updatePosition(double lat, double lon) {
        gps.updatePosition(lat, lon);
    }

    public void takeOff() {
        battery.drain(5);
        System.out.println("TakeOff");
    }

    public void land() {
        battery.drain(3);
        System.out.println("Land");
    }

    public double maxAltitude() {
        return 100.0;
    }

    public void startEngine() {
        battery.drain(2);
        System.out.println("Engine Start");
    }

    public void stopEngine() {
        battery.drain(1);
        System.out.println("Engine Stop");
    }

    public double maxSpeed() {
        return 60.0;
    }

    public double readTemperatureC() {
        battery.drain(1);
        return thermal.readTemperatureC();
    }

    public boolean detectHuman(double thresholdC) {
        battery.drain(1);
        return thermal.detectHuman(thresholdC);
    }

    public void send(String message) {
        battery.drain(1);
        System.out.println("ID=" + id +
                ", POS=" + gps.currentPosition() +
                ", MSG=" + message);
    }

    public String getDeviceId() {
        return id;
    }

    public String status() {
        return "ROBOT: " +
                Flyable.super.status() +
                " + " +
                Drivable.super.status();
    }
}

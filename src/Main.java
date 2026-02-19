public class Main {
    public static void main(String[] args) {

        RescueRobot robot = new RescueRobot("RR-01");

        robot.updatePosition(13.75, 100.50);

        robot.takeOff();
        System.out.println(robot.status());
        robot.land();

        robot.startEngine();
        System.out.println(robot.maxSpeed());
        robot.stopEngine();

        double temp = robot.readTemperatureC();
        System.out.println(temp);
        System.out.println(robot.detectHuman(36.5));

        robot.send("Found hotspot...");
    }
}

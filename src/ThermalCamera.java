public class ThermalCamera {
    public double readTemperatureC() {
        return 30 + Math.random() * 10;
    }

    public boolean detectHuman(double thresholdC) {
        return readTemperatureC() >= thresholdC;
    }
}

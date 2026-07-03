public class Main {

    public static void main(String[] args) {

        SmartMeter meter =
                new SmartMeter("SM001", 5000);

        System.out.println("Balance: " +
                meter.getCreditBalance());

        meter.recordConsumption(20);

        System.out.println("Balance after use: " +
                meter.getCreditBalance());

        meter.recordConsumption(100);

        System.out.println("Valve Open: " +
                meter.isValveOpen());

        meter.loadToken(3000);

        System.out.println("Balance after loading token: " +
                meter.getCreditBalance());

        System.out.println("Valve Open: " +
                meter.isValveOpen());
    }
}

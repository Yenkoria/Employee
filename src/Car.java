public class Car {
    public static void main(String[] args) {
        Car car = new Car();
        car.start();
    }
    private void startElectricity(){
        System.out.println("Electricity is started");

    }
    private void startCommand(){
        System.out.println("Command is started");

    }
    private void startFuelSystem(){
        System.out.println("Fuel System is started");

    }
    public void start(){
        startElectricity();
        startCommand();
        startFuelSystem();

    }
}

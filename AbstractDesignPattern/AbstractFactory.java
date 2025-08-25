package AbstractDesignPattern;
interface Vehicle{
    void start();
    void stop();
}

class Honda implements Vehicle{
    public void start(){
        System.out.println("Honda is starting");
    }
    public void stop(){
        System.out.println("Honda is Stopping");
    }
}
class BMW implements Vehicle{
    public void start(){
        System.out.println("BMW is starting");
    }
    public void stop(){
        System.out.println("BMW is Stopping");
    }
}
class Ferrari implements Vehicle{
    public void start(){
        System.out.println("Ferrari is starting");
    }
    public void stop(){
        System.out.println("Ferrari is Stopping");
    }
}

interface VehicleFactory{
    Vehicle getVehicle();
}

class HondaFactory implements VehicleFactory{
    public Vehicle getVehicle(){
        return new Honda();
    }
}
class BMWFactory implements VehicleFactory{
    public Vehicle getVehicle(){
        return new BMW();
    }
}
class FerrariFactory implements VehicleFactory{
    public Vehicle getVehicle(){
        return new Ferrari();
    }
}

public class AbstractFactory {
    public static void main(String[] args){
        VehicleFactory hondaFactory= new HondaFactory();
        Vehicle vehicle1=hondaFactory.getVehicle();
        vehicle1.start();
        vehicle1.stop();
        VehicleFactory BMWFactory= new BMWFactory();
        Vehicle vehicle2=BMWFactory.getVehicle();
        vehicle2.start();
        vehicle2.stop();
        VehicleFactory ferrariFactory= new FerrariFactory();
        Vehicle vehicle3=ferrariFactory.getVehicle();
        vehicle3.start();
        vehicle3.stop();
    }
}

package FactoryDesignPattern;
interface Vehicle {
    void start();
    void stop();
}

class Car implements Vehicle{
    public void start(){
        System.out.println("Car is starting....");
    }
    public void stop(){
        System.out.println("Car is stopping....");
    }
}

class Truck implements Vehicle{
    public void start(){
        System.out.println("Truck is starting....");
    }
    public void stop(){
        System.out.println("Truck is stopping....");
    }
}

class Bike implements Vehicle{
    public void start(){
        System.out.println("Bike is starting....");
    }
    public void stop(){
        System.out.println("Bike is stopping....");
    }
}

class VehicleFactory{
    public static Vehicle getVehicle(String VehicleType){
        if(VehicleType.equals("Car")){
            return new Car();
        }
        else if(VehicleType.equals("Truck")){
            return new Truck();
        }
        else if(VehicleType.equals("Bike")){
            return new Bike();
        }
        else{
            throw new IllegalArgumentException("Unknown Vehicle type");
        }
    }
}


public class Factory {
    public static void main(String[] args){
        Vehicle vehicle1=VehicleFactory.getVehicle("Car");
        vehicle1.start();
        vehicle1.stop();
        Vehicle vehicle2=VehicleFactory.getVehicle("Truck");
        vehicle2.start();
        vehicle2.stop();
        Vehicle vehicle3=VehicleFactory.getVehicle("Bike");
        vehicle3.start();
        vehicle3.stop();

    }
}

package BuilderDesignPattern;

class Car{
    private String engine;
    private int wheels;
    private int seats;
    private Car(CarBuilder builder){
        this.engine=builder.engine;
        this.wheels=builder.wheels;
        this.seats=builder.seats;
    }
    public String getEngine(){
        return this.engine;
    }

    public int getSeats(){
        return this.seats;
    }

    public int getWheels(){
        return this.wheels;
    }

    public static class CarBuilder{
        private String engine;
        private int wheels;
        private int seats;

        public CarBuilder engine(String engine){
            this.engine=engine;
            return this;
        }
        public CarBuilder wheels(int wheels){
            this.wheels=wheels;
            return this;
        }
        public CarBuilder seats(int seats){
            this.seats=seats;
            return this;
        }
        public Car build(){
            return new Car(this);
        }
    }
}

public class Builder {
    public static void main(String[] args){
        Car.CarBuilder carBuilder=new Car.CarBuilder();
        Car car=carBuilder.engine("New engine").wheels(4).seats(1).build();
        System.out.println(car.getEngine());
        System.out.println(car.getSeats());
        System.out.println(car.getWheels());

    }
}

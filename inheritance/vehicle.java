package inheritance;

public class vehicle {
    String brand; 
    int speed;
    vehicle(String brand, int speed) {
        this.brand = brand;
        this.speed = speed;
    }
    void display() {
        System.out.println("Vehicle brand name is: " + brand + " and top speed is: " + speed);
    }
}
class Car extends vehicle {
    int doors;
    String fuelType;
    Car(int doors, String brand, int speed, String fuelType) {
        super(brand, speed);
        this.fuelType = fuelType;
        this.doors = doors;
        System.out.println("Car constructor called");
    }
    @Override
    void display() {
        super.display();
        System.out.println("Brand: " + brand + ", Speed: " + speed + ", Doors: " + doors);
    }
}
class ElectricCar extends Car {
    int batteryLife;
    int chargingTime;

    ElectricCar(int batteryLife, int chargingTime, int doors, String fuelType, String brand, int speed) {
        super(doors, brand, speed, fuelType);
        this.batteryLife = batteryLife;
        this.chargingTime = chargingTime;
    }

    @Override
    void display() {
        super.display();
        System.out.println("Battery Life: " + batteryLife + ", Charging Time: " + chargingTime);
    }
}

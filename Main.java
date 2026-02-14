import java.util.Scanner;

interface IVehicle {
    void drive();
    void refuel();
    void displayInfo();
}

class Car implements IVehicle {
    private String brand;
    private String model;
    private String fuelType;

    public Car(String brand, String model, String fuelType) {
        this.brand = brand;
        this.model = model;
        this.fuelType = fuelType;
    }

    @Override
    public void drive() { System.out.println("Автомобиль " + brand + " " + model + " едет по дороге."); }
    @Override
    public void refuel() { System.out.println("Заправка автомобиля типом топлива: " + fuelType); }
    @Override
    public void displayInfo() { System.out.println("Тип: Автомобиль | Марка: " + brand + " | Модель: " + model); }
}

class Motorcycle implements IVehicle {
    private String type; // спортивный, туристический
    private double engineVolume;

    public Motorcycle(String type, double engineVolume) {
        this.type = type;
        this.engineVolume = engineVolume;
    }

    @Override
    public void drive() { System.out.println("Мотоцикл (" + type + ") мчится по шоссе."); }
    @Override
    public void refuel() { System.out.println("Заправка бака мотоцикла высокооктановым бензином."); }
    @Override
    public void displayInfo() { System.out.println("Тип: Мотоцикл | Категория: " + type + " | Объем двигателя: " + engineVolume + " см³"); }
}

class Truck implements IVehicle {
    private double capacity;
    private int axles;

    public Truck(double capacity, int axles) {
        this.capacity = capacity;
        this.axles = axles;
    }

    @Override
    public void drive() { System.out.println("Грузовик везет " + capacity + " тонн груза на " + axles + " осях."); }
    @Override
    public void refuel() { System.out.println("Заправка грузовика дизельным топливом."); }
    @Override
    public void displayInfo() { System.out.println("Тип: Грузовик | Грузоподъемность: " + capacity + " т | Оси: " + axles); }
}

class Bus implements IVehicle {
    private int passengerCapacity;

    public Bus(int passengerCapacity) {
        this.passengerCapacity = passengerCapacity;
    }

    @Override
    public void drive() { System.out.println("Автобус перевозит " + passengerCapacity + " пассажиров по маршруту."); }
    @Override
    public void refuel() { System.out.println("Заправка автобуса газом/дизелем."); }
    @Override
    public void displayInfo() { System.out.println("Тип: Автобус | Вместимость: " + passengerCapacity + " чел."); }
}



abstract class VehicleFactory {
    public abstract IVehicle createVehicle();
}


class CarFactory extends VehicleFactory {
    private String brand, model, fuel;
    public CarFactory(String brand, String model, String fuel) { this.brand = brand; this.model = model; this.fuel = fuel; }
    @Override
    public IVehicle createVehicle() { return new Car(brand, model, fuel); }
}

class MotorcycleFactory extends VehicleFactory {
    private String type;
    private double volume;
    public MotorcycleFactory(String type, double volume) { this.type = type; this.volume = volume; }
    @Override
    public IVehicle createVehicle() { return new Motorcycle(type, volume); }
}

class TruckFactory extends VehicleFactory {
    private double cap;
    private int axles;
    public TruckFactory(double cap, int axles) { this.cap = cap; this.axles = axles; }
    @Override
    public IVehicle createVehicle() { return new Truck(cap, axles); }
}

class BusFactory extends VehicleFactory {
    private int passengers;
    public BusFactory(int passengers) { this.passengers = passengers; }
    @Override
    public IVehicle createVehicle() { return new Bus(passengers); }
}


public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        VehicleFactory factory = null;

        System.out.println("Выберите тип транспорта: 1 - Car, 2 - Motorcycle, 3 - Truck, 4 - Bus");
        int choice = scanner.nextInt();
        scanner.nextLine();

        switch (choice) {
            case 1:
                System.out.print("Введите марку: "); String brand = scanner.nextLine();
                System.out.print("Введите модель: "); String model = scanner.nextLine();
                System.out.print("Введите тип топлива: "); String fuel = scanner.nextLine();
                factory = new CarFactory(brand, model, fuel);
                break;
            case 2:
                System.out.print("Введите тип (Sport/Touring): "); String type = scanner.nextLine();
                System.out.print("Введите объем двигателя: "); double vol = scanner.nextDouble();
                factory = new MotorcycleFactory(type, vol);
                break;
            case 3:
                System.out.print("Введите грузоподъемность (тонн): "); double cap = scanner.nextDouble();
                System.out.print("Введите кол-во осей: "); int axles = scanner.nextInt();
                factory = new TruckFactory(cap, axles);
                break;
            case 4:
                System.out.print("Введите количество мест: "); int seats = scanner.nextInt();
                factory = new BusFactory(seats);
                break;
            default:
                System.out.println("Ошибка выбора.");
                return;
        }


        IVehicle vehicle = factory.createVehicle();

        System.out.println("\n--- Результат ---");
        vehicle.displayInfo();
        vehicle.drive();
        vehicle.refuel();

        scanner.close();
    }
}
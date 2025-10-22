import java.util.ArrayList;
import java.util.List;

public class Main {

    /*
    public static Car[] getCarByBrend(Car[] cars, String brend) {
        if (cars == null || brend == null) {
            return new Car[0];
        }
        
        List<Car> result = new ArrayList<>();
        for (int i = 0; i < cars.length; i++) {
            Car car = cars[i];
            if (car != null && brend.equalsIgnoreCase(car.getBrand())) {
                result.add(car);
            }
        }
        return result.toArray(new Car[0]);
    }
    /* 
    public static void main(String[] args) {
        Car[] cars = {
            new Car(1, "Toyota", "Camry", 2022, "Black", 25000.0, "A123BC"),
            new Car(2, "BMW", "X5", 2023, "White", 55000.0, "B456DE"),
            new Car(3, "Toyota", "Corolla", 2021, "Red", 20000.0, "C789FG"),
            new Car(4, "Audi", "A4", 2022, "Blue", 35000.0, "D012HI"),
            new Car(5, "BMW", "M3", 2023, "Black", 65000.0, "E345JK"),
            new Car(6, "Toyota", "RAV4", 2022, "Silver", 30000.0, "F678LM")
        };
    System.out.println("Поиск Toyota");
        Car[] toyotaCars = getCarByBrend(cars, "Toyota");
        System.out.println("Найдено: " + toyotaCars.length);
        for (Car car : toyotaCars) {
            System.out.println(car);
        }
    }
    */
    public static Car[] getCarByBrendAndYearOperational(Car[] cars, String brend, int years) {
        if (cars == null || brend == null) {
            return new Car[0];
        }

        int currentYear = 2025;

        List<Car> result = new ArrayList<>();
        for (int i = 0; i < cars.length; i++) {
            Car car = cars[i];
            if(car != null && brend.equalsIgnoreCase(car.getBrand()) && (currentYear - car.getYear()) > years) {
                result.add(car);
            }
        }
        return result.toArray(new Car[0]);
        
    }
    
    public static void main(String[] args) {
        Car[] cars = {
            new Car(1, "Toyota", "Camry", 2022, "Black", 25000.0, "A123BC"),
            new Car(2, "BMW", "X5", 2023, "White", 55000.0, "B456DE"),
            new Car(3, "Toyota", "Corolla", 2021, "Red", 20000.0, "C789FG"),
            new Car(4, "Audi", "A4", 2022, "Blue", 35000.0, "D012HI"),
            new Car(5, "BMW", "M3", 2023, "Black", 65000.0, "E345JK"),
            new Car(6, "Toyota", "RAV4", 2022, "Silver", 30000.0, "F678LM")
        };
        System.out.println("Текущий год: 2025");
        System.out.println("Toyota старше 5 лет");
        Car[] toyotaYearCars = getCarByBrendAndYearOperational(cars, "Toyota", 5);
        for (int i = 0; i < toyotaYearCars.length; i++) {
            Car car = toyotaYearCars[i];
            int age = 2025 - car.getYear();
            System.out.println((i+1) + ". " + car.getModel() + " " + car.getYear() + "года (" + age + " лет)");
        }
        System.out.println("найдено: " + toyotaYearCars.length + " машин");
    }
}
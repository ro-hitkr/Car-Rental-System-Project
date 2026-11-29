import java.util.*;

class Car{
    private String carId;

    private String brand;

    private String model;

    private double basePricePerDay;

    private boolean isAvailable;

    public Car(String carId, String brand, String model, double basePricePerDay){
        this.carId = carId;
        this.brand = brand;
        this.model = model;
        this.basePricePerDay = basePricePerDay;
        this.isAvailable = true;
    }
    public String getCarId(){
        return carId;
    }
    public String getbrand(){
        return brand;
    }
    public String getmodel(){
        return model;
    }
    public double calculatePrice(int rentalDays){
        return basePricePerDay * rentalDays;
    }
    public boolean  isAvailable(){
        return isAvailable;
    }

    public void rent(){
        isAvailable = false;
    }

    public void returnCar(){
        isAvailable = true;
    }
    
}
class Customer{


    private String customerId;

    private String customerName;

    public Customer(String customerId, String customerName){
        this.customerId = customerId;
        this.customerName = customerName;
    }

    public String getcustomerId(){
        return customerId;
    }

    public String getName(){
        return customerName;
    }
}


class Rental{

    private Car car;

    private Customer customer;

    private int days;

    public Rental(Car car, Customer customer, int days){
        this.car = car;
        this.customer = customer;
        this.days = days;
    }

    public Car getCar(){
        return car;
    }

    public Customer getCustomer(){
        return customer;
    }

    public int getDays(){
        return days;
    }

}


class CarRentalSystem{
    
    private List<Car> cars;
    
    
    private List<Customer> customers;
    
    
    private List<Rental> rentals;

    public CarRentalSystem(){
        cars = new ArrayList<>();
        customers = new ArrayList<>();
        rentals = new ArrayList<>();

    }

    public void addCar(Car car){
        cars.add(car);
    }
    public void addCustomer(Customer customer){
        customers.add(customer);
    }

    public void rentCar(Car car, Customer customer, int days){
        if(car.isAvailable()){
            car.rent();
            rentals.add(new Rental(car, customer, days));
            
        }else{
            System.out.println("Car is not availble for rent");
        }
    }
public void returnCar(Car car){
    car.returnCar();
    Rental rentalToRemove = null;
    for(Rental rental: rentals){
        if(rental.getCar() == car){
            rentalToRemove = rental;
            break;
        }
    }
    if(rentalToRemove != null){
        rentals.remove(rentalToRemove);
        System.out.println("Car returned successfully");
    }else{
        System.out.println("Car was not returned!");
    }
}

public void menu(){
    Scanner sc = new Scanner(System.in);

    while(true){
        System.out.println("========== Car Rental System ========");
        System.out.println("1. Rent a Car");
        System.out.println("2. Return a car");
        System.out.println("3. Exit");
        System.out.println("Enter your choice: ");
        
        int choice = sc.nextInt();
        sc.nextLine();

        if(choice == 1){
            System.out.println("\n == Rent a Car\n");
            System.out.println("Enter your name");
            String customerName = sc.nextLine();

            System.out.println("\nAvailable Cars: ");
            for(Car car: cars){
                if(car.isAvailable()){
                    System.out.println(car.getCarId() + " - " + car.getbrand() + " - " + car.getmodel());
                }
            }
            System.out.println("\nEnter the car ID you want to rent: ");
            String carId = sc.nextLine();

            System.out.println("Enter the number of days for rental: ");
            int days= sc.nextInt();
            sc.nextLine();

            Customer newCustomer = new Customer("CUS" + (customers.size()+1), customerName);
            addCustomer(newCustomer);

            Car selectCar = null;
            for(Car car : cars){
                if(car.getCarId().equals(carId) && car.isAvailable()){
                    selectCar = car;
                    break;
                }
            }
            if(selectCar!=null){
                double totalPrice = selectCar.calculatePrice(days);
                System.out.println("\n== Rental Information == \n");
                System.out.println("Customer ID: "+newCustomer.getcustomerId());
                System.out.println("Customer name: "+newCustomer.getName());
                System.out.println("Car: "+selectCar.getbrand()+" "+selectCar.getmodel());
                System.out.println("Rental Days: "+days);
                System.out.println("Total Price: $"+ totalPrice);

                System.out.println("\nConfirm Rental (Y/N)");
                String confirm = sc.nextLine();

                if(confirm.equalsIgnoreCase("Y")){
                    rentCar(selectCar, newCustomer, days);
                    System.out.println("\n Car rented successful.");
                }else{
                    System.out.println("\nRental Canceled");
                }
            }else{
                System.out.println("\nInvalid car selection or car not available for rent.");
            }
            
        }else if(choice==2){
            System.out.println("\n==Return a car ==\n");
            System.out.println("Enter the car ID you want to return: ");
            String carId = sc.nextLine();

            Car carToRetrun = null;
            for(Car car: cars){
                if(car.getCarId().equals(carId)&&!car.isAvailable()){
                    carToRetrun = car;
                    break;
                }
            }
            if(carToRetrun!=null){
                Customer customer = null;
                for(Rental rental:rentals){
                    if(rental.getCar() == carToRetrun){
                        customer = rental.getCustomer();
                        break;
                    }
                }
                if(customer!=null){
                    returnCar(carToRetrun);
                    System.out.println("Car returned successfully by "+customer.getName());
                }else{
                    System.out.println("Car was not rented or rental information is missinig.");
                }
            }else{
                System.out.println("invalid car ID or car is not rented.");
            }
        }else if(choice==3){
            break;
        }else{
            System.out.println("Invalid coice. Enter a valid coice");
        }
    }
    System.out.println("\nThank you for usingthe Car Rental System!");
}

}
public class Main{
public static void main(String[] args) {
 CarRentalSystem rentalSystem = new CarRentalSystem();
    Car car1 = new Car("C001", "Toyota", "Camry", 60.0);
    Car car2 = new Car("C002", "Honda", "Accord", 70.0);
    Car car3 = new Car("C003", "Mahindra", "Thar", 160.0);
    rentalSystem.addCar(car1);
    rentalSystem.addCar(car2);
    rentalSystem.addCar(car3);

    rentalSystem.menu();
}
}


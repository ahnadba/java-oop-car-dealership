package project.hw4.cardealership;

import java.io.IOException;

import java.util.ArrayList;
import java.io.*;
import java.util.Scanner;

public class CarDealership {
    public static <T extends Employee> void sorted(ArrayList<T> array) {
        for (int i = 0; i < array.size() - 1; i++) {
            for (int j = i + 1; j < array.size(); j++) {
                if (array.get(i).compareTo(array.get(j)) < 0) {
                    T temp = array.get(i);
                    array.set(i, array.get(j));
                    array.set(j,temp );
                }
            }
        }
    }

    public static void main(String[] args) throws IOException {
        String sold = "Sold.txt";


        ArrayList<Car> Car = new ArrayList<>();
        ArrayList<Employee> Employee = new ArrayList<>();
        //load cars from the file CarDealership.txt that is found in the homework package.
        try (BufferedReader reader = new BufferedReader(new FileReader("CarDealership.txt"))) {
            String line;
            while ((line = reader.readLine()) != null) {
                try {
                    String[] carData = line.split(" ");
                    int carNumber = Integer.parseInt(carData[0]);
                    int manufacturingYear = Integer.parseInt(carData[1]);
                    String manufacturer = carData[2];
                    int mileage = Integer.parseInt(carData[3]);
                    double price = Double.parseDouble(carData[4]);

                    Car car = new Car(carNumber, manufacturingYear, manufacturer, mileage, price);
                    Car.add(car);

                } catch (IllegalArgumentException e) {
                    System.out.println("Warning: " + e.getMessage());
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
//load employees from the file Employee.txt that is found in this path: "C:\Users\תקשורת נחף\IdeaProjects\HW4oop\Employee.txt" in the homework package, can't type the whole path because it has hebrew chars.
        try (BufferedReader reader = new BufferedReader(new FileReader("Employee.txt"))) {
            String line;
            while ((line = reader.readLine()) != null) {
                try {
                    String[] employeeData = line.split(" ");
                    String name = employeeData[0];
                    String id = employeeData[1];
                    int salesNumber = Integer.parseInt(employeeData[2]);

                    Employee employee = new Employee(name, id, salesNumber);
                    Employee.add(employee);

                } catch (IllegalArgumentException e) {
                    System.out.println("Warning: " + e.getMessage() + " Skipping invalid oopHW4.employee data.");
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }


        Scanner scanner = new Scanner(System.in);
        enum menua {
            DISPLAY_EMPLOYEE, DISPLAY_CARS, SELL_CAR, ADD_CAR, EXIT;
        }
        boolean x = true;
        while (x){
        System.out.println("Choose what you want to do:");
        System.out.println("1. Display Employees.");
        System.out.println("2. Display unsold cars.");
        System.out.println("3. Sell a car.");
        System.out.println("4. Add a car.");
        System.out.println("5. Exit.");
        System.out.println(" ");
        System.out.println("Enter your choice: ");
        int choice = scanner.nextInt();
        menua menu = menua.values()[choice - 1];

            switch (menu) {
                case DISPLAY_EMPLOYEE:
                    sorted(Employee);
                    for (Employee employee : Employee) {
                        System.out.println(employee);
                    }
                    break;

                case DISPLAY_CARS:
                    System.out.println("List of unsold cars:");
                    for (Car cars : Car) {
                        System.out.println(cars);
                    }
                    break;

                case SELL_CAR:
                    sellCar(Car, Employee, sold);
                    break;

                case ADD_CAR:
                    addCar(Car);
                    break;

                case EXIT:
                    saveUnsoldCars(Car, "CarDealership.txt");
                    System.out.println("Please wait while we save changes, Exiting...");
                    x = false;
                    break;
                default:
                    System.out.println("Invalid option, please select a valid number.");
            }

        }
    }
        public static void sellCar(ArrayList<Car> Car, ArrayList<Employee> Employee,String path) {
            Scanner scanner = new Scanner(System.in);

            // Select Employee
            Employee selectedemp = null;
            while (selectedemp == null) {
                try {
                    System.out.println("Please first choose an oopHW4.employee by entering his ID number:");
                    for (Employee emp : Employee) {
                        System.out.println("Employee name: " + emp.getEmployeeName() + " | ID: " + emp.getID());
                    }
                    System.out.println("Enter ID: ");
                    String id = scanner.nextLine();
                    boolean found = false;
                    for (Employee emp : Employee) {
                        if (id.equals(emp.getID())) {
                            selectedemp = emp;
                            found = true;
                            break;
                        }
                    }

                    if (!found) {
                        throw new IllegalArgumentException("Enter a valid Employee ID number.");
                    }

                } catch (IllegalArgumentException e) {
                    System.out.println(e.getMessage());
                }
            }

            // Select Car
            Car selectedcar = null;
            while (selectedcar == null) {
                try {
                    System.out.println("Please choose a car by entering its number:");
                    for (Car cars : Car) {
                        System.out.println(cars);
                    }
                    System.out.println("Enter car number: ");
                    int num = scanner.nextInt();
                    scanner.nextLine(); // Consume newline
                    boolean found = false;
                    for (Car cars : Car) {
                        if (cars.getCarNumber() == num) {
                            selectedcar = cars;
                            found = true;
                            break;
                        }
                    }

                    if (!found) {
                        throw new IllegalArgumentException("Enter a valid car number.");
                    }

                } catch (IllegalArgumentException e) {
                    System.out.println(e.getMessage());
                }
            }

            try {
                selectedemp.sell(selectedcar, path);
                Car.remove(selectedcar);
                updateEmployeeSalesCount(Employee, selectedemp,"Employee.txt");
                saveUnsoldCars(Car, "CarDealership.txt");
                System.out.println("Car sold successfully!");
            } catch (IOException e) {
                System.out.println(e.toString());
            } catch (NullPointerException f) {
                System.out.println(f.toString());
            }


        }

public static void addCar(ArrayList<Car> cars){
    Scanner scanner = new Scanner(System.in);
    System.out.println("Adding a new car.");

    boolean validCar = false;
    while (!validCar) {
        try {
            System.out.println("Enter a car number (6 digits): ");
            int carnumber = scanner.nextInt();

            System.out.println("Enter Manufacturing Year (between 2017 and current year): ");
            int year = scanner.nextInt();
            scanner.nextLine();  // Consume newline

            System.out.println("Enter manufacturer: ");
            String manu = scanner.nextLine();

            System.out.println("Enter Mileage: ");
            int mile = scanner.nextInt();

            System.out.println("Enter price: ");
            double price = scanner.nextDouble();

            // Attempt to create a new Car object
            Car newcar = new Car(carnumber, year, manu, mile, price);
            cars.add(newcar);
            System.out.println("Car added successfully!");
            validCar = true; // Exit the loop

        } catch (IllegalArgumentException e) {
            System.out.println("Couldn't add car: " + e.getMessage() + ". Please enter valid details.");
            scanner.nextLine(); // Clear the buffer
        }
    }

}
    private static void updateEmployeeSalesCount(ArrayList<Employee> employees, Employee selectedEmployee, String filePath) {
        selectedEmployee.employeeSales++;
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filePath))) {
            for (Employee emp : employees) {
                writer.write(emp.toString());
                writer.newLine();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }

    }

    private static void saveUnsoldCars(ArrayList<Car> cars, String filePath) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filePath))) {
            for (Car car : cars) {
                writer.write(car.toString());
                writer.newLine();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }



    }


package project.hw4.cardealership;

import org.jetbrains.annotations.NotNull;

import java.io.FileWriter;
import java.io.IOException;

public class Employee implements Comparable<Employee>{
private String employeeName;
private String ID;
public int employeeSales;


    public Employee(String employeeName, String ID, int employeeSales) throws IllegalArgumentException {
        if (!employeeName.matches("[a-z A-Z]+")) {
            throw new IllegalArgumentException("Employee name must contain only letters.");
        }
        if (ID.length() != 9) {
            throw new IllegalArgumentException("ID must be 9 digits.");
        }
        if (employeeSales < 0) {
            throw new IllegalArgumentException("Sales number cannot be negative.");
        }

        this.employeeName = employeeName;
        this.ID = ID;
        this.employeeSales = employeeSales;
    }

public void sell(Car car,String path) throws IOException {
    car.sold(path);
    try (FileWriter write = new FileWriter(path,true)) {
        write.write("\n");
        write.write(this.toString());
    }


}
public double salary(){
        return 6000 + (this.employeeSales*100);

}
@Override
public String toString(){
return employeeName+" "+ID+" "+employeeSales+" "+salary();


}


    @Override
    public int compareTo(@NotNull Employee o) {
        return Integer.compare(this.employeeSales, o.employeeSales);
    }

    public String getEmployeeName() {
        return employeeName;
    }

    public String getID() {
        return ID;
    }

    public int getEmployeeSales() {
        return employeeSales;
    }
}

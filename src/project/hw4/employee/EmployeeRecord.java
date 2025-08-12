package project.hw4.employee;

public record EmployeeRecord(int ID, String name, int age, String department, String designation){

@Override
public String toString() {
return "Employee ID: " +ID + "\nEmployee Name: " + name + "\nEmployee Age: " + age+ "\nDepartment: " + department +"\nDesignation: " + designation;

    }


}



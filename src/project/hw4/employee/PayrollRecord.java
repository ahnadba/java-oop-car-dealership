package project.hw4.employee;

public record PayrollRecord(int ID, double salary, double bonus, double tax) {


    public double Total(){
        return salary+bonus - tax;
    }

@Override
public String toString(){
        return "Employee ID: " + ID + "\nEmployee Salary: " + salary + "\nBonus: " + bonus + "\nTax total: " + tax + "\nEmployee Total Salary(After bonus and tax): " + Total();


}





}

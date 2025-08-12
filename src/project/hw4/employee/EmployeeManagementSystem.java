package project.hw4.employee;

public class EmployeeManagementSystem {
    public static void main(String[] args) {
        EmployeeRecord emp1 = new EmployeeRecord(211610340, "Ahmad", 30, "Engineering", "Software Engineer");
        EmployeeRecord emp2 = new EmployeeRecord(322125512, "Rani", 28, "Marketing", "Marketing Manager");

        PayrollRecord pay1 = new PayrollRecord(211610340, 5000, 500, 700);
        PayrollRecord pay2 = new PayrollRecord(322125512, 6000, 400, 800);

        LeaveRecord leave1 = new LeaveRecord(211610340, 20, 5);
        LeaveRecord leave2 = new LeaveRecord(322125512, 15, 7);

        AttendanceRecord attendance1 = new AttendanceRecord(211610340, 22, 20);
        AttendanceRecord attendance2 = new AttendanceRecord(322125512, 26, 19);
        System.out.println("-----Employee Management System-----");
        System.out.println("");
        System.out.println("Employee personal info: \n");
        System.out.println(emp1);
        System.out.println("-----");
        System.out.println(emp2);
        System.out.println("----------------------");
        System.out.println("Employee salary info:\n");
        System.out.println(pay1);
        System.out.println("-----");
        System.out.println(pay2);
        System.out.println("----------------------");
        System.out.println("Employee leaves info:\n");
        System.out.println(leave1);
        System.out.println("-----");
        System.out.println(leave2);
        System.out.println("----------------------");
        System.out.println("Employee attendance info: \n");
        System.out.println(attendance1);
        System.out.println("-----");
        System.out.println(attendance2);










    }






}

package project.hw4.employee;

public record AttendanceRecord(int ID, int totalWorkingDays, int daysPresent) {

    public double presentPer(){
        double v =  (((double) daysPresent / totalWorkingDays) * 100);
        return v;
    }


    @Override
    public String toString(){
        return
                "Employee ID: " + ID + "\nTotal Working Days: " + totalWorkingDays + "\nEmployee present days: " + daysPresent + "\nEmployee present percentage: " + String.format("%.2f",presentPer())+ "%";
    }

}

package project.hw4.employee;

public record LeaveRecord(int ID, double totalLeaves, double leavesTaken) {

    public double leavesLeft(){
        return totalLeaves - leavesTaken;
    }


@Override
public String toString(){
        return
                "Employee ID: " + ID+ "\nTotal leaves: " + totalLeaves + "\nLeaves taken by the Employee: " + leavesTaken + "\nTotal leaves left for the oopHW4.employee: " + leavesLeft();

}


}

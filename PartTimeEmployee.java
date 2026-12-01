public class PartTimeEmployee extends Employee {

private double hourlyRate;
private int hoursWorked;

public PartTimeEmployee(int id,  String name, double hourlyRate,  int hoursWorked) {
//part time will requrie an id, name, hourly rate, and the hours they worked.
super(id, name);

this.hourlyRate = hourlyRate;
this.hoursWorked = hoursWorked;
    }

    @Override
    public double calculatePay() {
        return hourlyRate * hoursWorked;
    }
}
// its the hourly rate for employee since well partime 
// read this// if you guys want to add an overtime we can but ill leave that up to yall
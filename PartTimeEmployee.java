
public class PartTimeEmployee extends Employee {

private double hourlyRate;
private int hoursWorked;

public PartTimeEmployee(int id,  String name, FilingStatus status, double hourlyRate,  int hoursWorked) {
//part time will requrie an id, name, hourly rate, and the hours they worked.
super(id, name, status);

this.hourlyRate = hourlyRate;
this.hoursWorked = hoursWorked;
    }

    @Override
    public double calculateGrossPay() {
        return hourlyRate * hoursWorked;
    }

    @Override 
    public double calculateTax(Employee employee, double income){
        TaxCalculator taxCalculator = employee.getStatus().createTaxCalculator(income);
        return taxCalculator.calculateTax(income);
    }

    @Override 
    public double calculateNetPay(double grossPay, double taxAmount){
        return grossPay - taxAmount;
    }
}
// its the hourly rate for employee since well partime 
// read this// if you guys want to add an overtime we can but ill leave that up to yall
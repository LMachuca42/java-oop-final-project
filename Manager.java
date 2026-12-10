
public class Manager extends FullTimeEmployee {

    private double bonus;

    public Manager(int id,String name, FilingStatus status, double salary, double bonus) {
super(id, name, status, salary);
this.bonus = bonus;
    }
//so whats needed is the name, id, salary, and also bonus(as of right now bonus is only for manager)
    @Override
    public double calculateGrossPay() {
        return super.calculateGrossPay() + bonus;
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

//its similar to employee but manager gets a bonus with his/her pay.
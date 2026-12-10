
public class FullTimeEmployee extends Employee {

    private double salary;

    public FullTimeEmployee(int id, String name, FilingStatus status, double salary) {
// just needs id, name, and salary (we could also have a bonus or something else maybe)
        super(id, name, status);
        this.salary = salary;
    }


    @Override
    public double calculateGrossPay() {
        return salary;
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
//this shows full time employee also with their salary if uh wanting to list what it uses its inheritance and poly.
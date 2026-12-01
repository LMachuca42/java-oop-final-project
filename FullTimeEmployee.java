public class FullTimeEmployee extends Employee {

    private double salary;

    public FullTimeEmployee(int id, String name, double salary) {
// just needs id, name, and salary (we could also have a bonus or something else maybe)
        super(id, name);
        this.salary = salary;
    }

    @Override
    public double calculatePay() {
        return salary;
    }
}
//this shows full time employee also with their salary if uh wanting to list what it uses its inheritance and poly.
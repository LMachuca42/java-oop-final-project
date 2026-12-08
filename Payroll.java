import java.util.ArrayList;

public class Payroll {

    private ArrayList<Employee> employees;

    public Payroll() {
        employees = new ArrayList<>();
    }

    public void addEmployee(Employee employee) {
        employees.add(employee);
    }
//so above is to bascially add employees but then right underneath its to give the employee a random id/name as well
    public void viewEmployees() {

        if(employees.isEmpty()){
            System.out.println("No employees found.");
            return;
        }

        System.out.println("\nEmployee List");

        for(Employee e : employees) {

            System.out.println(
                    "ID: " + e.getId()
                    + " | Name: " + e.getName()
            );
        }
    }

    public void removeEmployee(int id) {

        for(int i = 0; i < employees.size(); i++) {

            if(employees.get(i).getId() == id) {

                employees.remove(i);
                Employee.totalEmployees--;

                System.out.println(
                        "Employee Removed."
                );
//removes the employee but you got to put the exact id you give or itll fail
                return;
            }
        }

        System.out.println(
                "Employee Not Found/DNE."
        );
    }
// so if you put a remove but an id that doesn't exisit itll print whats above.
    public void generateReport() {
        
        if (employees.isEmpty()) {
            System.out.println("No employees found.");
            return;
        }

        System.out.println("\nPayroll Report");
        
        System.out.printf( "%-30s %-30s %-30s %-30s%n", "Employee", "Gross Pay", "Tax", "Net Pay");

        for(Employee e : employees) {
    double gross = e.calculateGrossPay();
    double tax = e.calculateTax(e, gross);
    double net = e.calculateNetPay(gross, tax);

            System.out.printf("%-30s $%-29.2f $%-29.2f $%-29.2f%n", e.getName(),gross,tax,net);
        }
    }
}
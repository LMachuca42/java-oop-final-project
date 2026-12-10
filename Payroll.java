
import java.util.ArrayList;

public class Payroll {

    private ArrayList<Employee> employees;

    public Payroll() {
        employees = new ArrayList<>();
    }
    // added to check if another employee exists with the same id
    public boolean employeeExists(int id) {
        for (Employee e : employees) {
            if (e.getId() == id) {
                return true;
            }
        }
        return false;
    }

    public void addEmployee(Employee employee) {
        //employees.add(employee);
        // added this so that we don't have two employees with the same name and id
        for (Employee e : employees) {
            if (e.getId() == employee.getId()) {
                System.out.println("An employee with this ID already exists.");
                System.out.println("Employee was not added.");
                return;
            }
        }
        employees.add(employee);
        System.out.println("Employee added successfully.");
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

        // added the Id to the report in order to differentiate two people with the same name
        System.out.println("\nPayroll Report");
        
        System.out.printf( "%-25s %-25s %-25s %-25s %-25s%n", "ID", "Employee", "Gross Pay", "Tax", "Net Pay");

        for(Employee e : employees) {
    double gross = e.calculateGrossPay();
    double tax = e.calculateTax(e, gross);
    double net = e.calculateNetPay(gross, tax);

            System.out.printf("%-25s %-25s $%-24.2f $%-24.2f $%-24.2f%n", e.getId(), e.getName(),gross,tax,net);
        }
    }
}
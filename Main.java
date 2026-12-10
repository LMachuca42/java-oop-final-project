//so for this class its the main aka payroll system. 
//basically you are given a up to 5 options but some options have suboptions 
//for instance adding an employee has 3 suboptions regarding job positions etc.
//then you can remove or generate report to show then close to stop it.
//currently there is only manager, fulltime employee, partime and thats it.




import java.util.Scanner;


public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        Payroll payroll =  new Payroll();

    int choice;

            do {    // add notes for the do while loop etc etc//
    System.out.println("\n===== PAYROLL SYSTEM =====");

    System.out.println( "1. Employee List");      //this whole area just mainly for the basics if you want to add another position or get into more detail just add on//

    System.out.println("2. Add Employee");

    System.out.println("3. Remove Employee");

    System.out.println("4. Generate Report");

    System.out.println("5. Close");

    System.out.print("Choose an option boss: ");

                choice = input.nextInt();

                switch(choice) {

                    case 1:
    //case one is mainly viewing list
                        payroll.viewEmployees();
                        break;

                    case 2:
    //then 2 is for adding an employee which would go off on position then the salary etc
    System.out.println( "\nA. Manager");

    System.out.println( "B. Full-Time");
    
    System.out.println("C. Part-Time");

    System.out.print( "Choice: ");
    //so far this the choices you have up to three from manager,fulltime,then part-time, if wanna add more go ahead.
                        char type =   input.next()
                                        .toUpperCase()
                                        .charAt(0);

    System.out.print("ID: ");
    //pause
    int id =  input.nextInt();
            input.nextLine();
        
    // adds message to the console regarding an employee with the same id existing
    if (payroll.employeeExists(id)) {
        System.out.println("An employee with this ID already exists.");
        System.out.println("Employee was not added.");
        break;
    }

    System.out.print( "Name: ");

    String name =input.nextLine();

    Employee.FilingStatus status = PayrollConsole.readFilingStatus(input);

                    if(type == 'A') {
    System.out.print( "Salary: ");
                double salary =input.nextDouble();
                
    System.out.print( "Bonus: ");
    double bonus =   input.nextDouble();
    payroll.addEmployee(
        new Manager( id, name, status, salary, bonus));
    }
    
    
    
    else if(type == 'B') {



    System.out.print("Salary: ");
    double salary =  input.nextDouble();
    payroll.addEmployee(  new FullTimeEmployee(id,name, status, salary));
    }
    
    
    
    else if(type == 'C') {
    System.out.print( "Hourly Rate: ");
    double rate =  input.nextDouble();
    System.out.print( "Hours Worked: ");
    int hours = input.nextInt();
    payroll.addEmployee(new PartTimeEmployee(id,name, status, rate, hours));
        }
    
    
    
//okay so its else if so basically if uh you have a manager selected you have to put salary and bonus
// however if you put fulltime then you just only get salary no bonus (we could add one or other stuff up to yall)
// then lastly c is for part time so its the rate then how many hours they worked.
                    break;
//pause 2 (pauses are just breaks the notes just for me to keep on track. holy idk what i did)
                case 3:

 System.out.print( "Enter ID: ");
 int removeId =  input.nextInt();
  payroll.removeEmployee(removeId);

   break;

                case 4:
  payroll.generateReport();
                  
                    break;
// this will generate the report so if done right itll show everyone now if there is no one then it shows nothing. perhaps could be changed
                case 5:
//lastly the last choice just closes the program and ends with it saying the prompt below. I have it as boss because i mean the boss sees the payroll
System.out.println( "Goodbye have a great day boss!");

                    break;
            }

        } while(choice != 5);

 System.out.println( "\nTotal Employees: "  + Employee.totalEmployees);
     input.close();
    }
}

//can someone make it to where if i put list itll just say something like "no employees" or something if possible


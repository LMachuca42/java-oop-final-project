
import java.util.Scanner;

public class PayrollConsole {
    public static Employee.FilingStatus readFilingStatus(Scanner input){
    while (true){
        System.out.println("1. Single");
        System.out.println("2. Married Filing Jointly");
        System.out.println("3. Married Filing Separately");
        System.out.println("4. Head of Household");
        System.out.println("5. Qualifying Surviving Spouse");
        System.out.print("Choose filing status: ");
        
        if (!input.hasNextInt()){
            System.out.println("Please choose a number 1-5.");
            input.nextLine();
            continue;
        }
        int statusChoice = input.nextInt();

        switch (statusChoice) {
            case 1: return Employee.FilingStatus.SINGLE_FILER; 
            case 2: return Employee.FilingStatus.MARRIED_FILING_JOINTLY; 
            case 3: return Employee.FilingStatus.MARRIED_FILING_SEPARATELY; 
            case 4: return Employee.FilingStatus.HEAD_OF_HOUSEHOLD_FILER; 
            case 5: return Employee.FilingStatus.QUALIFYING_SURVIVING_SPOUSE_FILER; 
            default: System.out.println("Choose a status from 1 to 5.");
            }
        }
    }
}

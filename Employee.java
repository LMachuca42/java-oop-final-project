
public abstract class Employee {

private int id;
private String name;
public enum FilingStatus {
        SINGLE_FILER{
                @Override
                public TaxCalculator createTaxCalculator(double income){
                        return new SingleFiler(income);
                }
        }, 
       
        MARRIED_FILING_JOINTLY{
                @Override 
                public TaxCalculator createTaxCalculator(double income){
                        return new MarriedFilingJointly(income);
                }
        },
 
        MARRIED_FILING_SEPARATELY{
                @Override 
                public TaxCalculator createTaxCalculator(double income){
                        return new MarriedFilingSeparately(income);
                }

        },
 
        HEAD_OF_HOUSEHOLD_FILER{
                @Override
                public TaxCalculator createTaxCalculator(double income){
                        return new HeadOfHouseholdFiler(income);
                }
        },

        QUALIFYING_SURVIVING_SPOUSE_FILER{
                @Override 
                public TaxCalculator createTaxCalculator(double income){
                        return new QualifyingSurvivingSpouseFiler(income);
                }

        };

        abstract TaxCalculator createTaxCalculator(double income);
}
private FilingStatus filingStatus;

public static int totalEmployees = 0;

public Employee(int id, String name, FilingStatus status) {
        this.id = id;
        this.name = name;
        this.filingStatus = status;
        totalEmployees++;
 }

public int getId() {
        return id;
}

public String getName() {
        return name;
    }

public FilingStatus getStatus(){
        return filingStatus; 
}

public abstract double calculateGrossPay();
public abstract double calculateTax(Employee employee, double income);
public abstract double calculateNetPay(double grossPay, double taxAmount);
}

//this is for all employees but specifcally this is just for common info thats not supposed to be altered. like the names and id is for all classes.
//i don't know if itll make sense to you guys but yall can see what i mean im bad at explaining


interface TaxCalculator {
    double SOCIAL_SECURITY = 0.062; // 6.2% rate
    double MEDICARE = 0.0145; // 1.45% rate
    double calculateTax(double income);
}


/* 
NOTE:
There are five filing statuses in the US tax system:
Single, Married Filing Jointly, Married Filing Separately, Head of Household, and Qualifying Surviving Spouse. 
Each filing status has its own tax brackets and rules for calculating taxes owed.
*/
class SingleFiler implements TaxCalculator { 
    
    private static final double STANDARD_DEDUCTION = 16100; // Deductible used for calculating taxable income. 
    private double taxBrackets[][]; // 2D array. Each row holds the maximum amount of income  that can be taxed at its tax rate (decimal)
    private double taxableIncome; // The amount that is eligible to be taxed by the federal income tax. 

    // Constructor calculates taxable income and also initalizes the tax brackets unique to the filing status.
    public SingleFiler(double income){
        taxableIncome = Math.max(0, income - STANDARD_DEDUCTION);
        taxBrackets = new double [][]
        {{12400, 0.10,}, {38000, 0.12}, {55300, 0.22}, {96075, 0.24}, {54450, 0.32}, 
        {384375, 0.35}, {Math.max(0, taxableIncome - 640600), 0.37}};
    }

    @Override
    public double calculateTax(double income){
        double federalTax = 0; 

        // If there's no taxable income, then federal income tax is automatically 0. Just add the social security and medicare taxes to get final tax.
        if (taxableIncome == 0){
            return (income * MEDICARE) + (Math.min(income, 184500) * SOCIAL_SECURITY);
        }

        // This loop calculates the progressive federal tax. 
        for (int i = 0; i < taxBrackets.length; i++){
            if (taxableIncome - taxBrackets[i][0] > 0){
                federalTax += taxBrackets[i][0] * taxBrackets[i][1];
                taxableIncome -= taxBrackets[i][0];
            }
            else{
                federalTax += (taxableIncome * taxBrackets[i][1]);
                break;
            }
        }

        return federalTax + (income * MEDICARE) + (Math.min(income, 184500) * SOCIAL_SECURITY);
    }
}

class MarriedFilingJointly implements TaxCalculator {
    private static final double STANDARD_DEDUCTION = 32200; // Deductible used for calculating taxable income. 
    private double taxBrackets[][]; // 2D array. Each row holds the maximum amount of income  that can be taxed at its tax rate (decimal).
    private double taxableIncome; // The amount that is eligible to be taxed by the federal income tax. 

    // Constructor initalizes the tax brackets unique to the filing status and also calculates taxable income. 
    public MarriedFilingJointly(double income){
        taxableIncome = Math.max(0, income - STANDARD_DEDUCTION);
        taxBrackets = new double [][]
        {{24800, 0.10,}, {76000, 0.12}, {110600, 0.22}, {192150, 0.24}, {108900, 0.32}, 
        {256250, 0.35}, {Math.max(0, taxableIncome - 768700), 0.37}};
    }

    @Override
    public double calculateTax(double income){
        double federalTax = 0; 

        // If there's no taxable income, then federal income tax is automatically 0. Just add the social security and medicare taxes to get final tax.
        if (taxableIncome == 0){
            return (income * MEDICARE) + (Math.min(income, 184500) * SOCIAL_SECURITY);
        }

        // This loop calculates the progressive federal tax. 
        for (int i = 0; i < taxBrackets.length; i++){
            if (taxableIncome - taxBrackets[i][0] > 0){
                federalTax += taxBrackets[i][0] * taxBrackets[i][1];
                taxableIncome -= taxBrackets[i][0];
            }
            else{
                federalTax += (taxableIncome * taxBrackets[i][1]);
                break;
            }
        }

        return federalTax + (income * MEDICARE) + (Math.min(income, 184500) * SOCIAL_SECURITY);
    }

}

/*
NOTE:
    For simplicity, this class assumes each spouse
    reports their own individual income rather than 
   their allocated share of community income.

    Community property income allocation rules are
    not implemented. This is a simplified tax
    calculation. 
 */
class MarriedFilingSeparately implements TaxCalculator {
    private static final double STANDARD_DEDUCTION = 16100; // Deductible used for calculating taxable income. 
    private double taxBrackets[][]; // 2D array. Each row holds the maximum amount of income  that can be taxed at its tax rate (decimal)
    private double taxableIncome; // The amount that is eligible to be taxed by the federal income tax. 

    public MarriedFilingSeparately(double income){
        taxableIncome = Math.max(0, income - STANDARD_DEDUCTION);
        taxBrackets = new double [][]
        {{12400, 0.10,}, {38000, 0.12}, {55300, 0.22}, {96075, 0.24}, {54450, 0.32}, 
        {128125, 0.35}, {Math.max(0, taxableIncome - 384350), 0.37}};
    }

    @Override
    public double calculateTax(double income){
        double federalTax = 0; 

        // If there's no taxable income, then federal income tax is automatically 0. Just add the social security and medicare taxes to get final tax.
        if (taxableIncome == 0){
            return (income * MEDICARE) + (Math.min(income, 184500) * SOCIAL_SECURITY);
        }

        // This loop calculates the progressive federal tax. 
        for (int i = 0; i < taxBrackets.length; i++){
            if (taxableIncome - taxBrackets[i][0] > 0){
                federalTax += taxBrackets[i][0] * taxBrackets[i][1];
                taxableIncome -= taxBrackets[i][0];
            }
            else{
                federalTax += (taxableIncome * taxBrackets[i][1]);
                break;
            }
        }

        return federalTax + (income * MEDICARE) + (Math.min(income, 184500) * SOCIAL_SECURITY);
    }
}

class HeadOfHouseholdFiler implements TaxCalculator {
    private static final double STANDARD_DEDUCTION = 24150; // Deductible used for calculating taxable income. 
    private double taxBrackets[][]; // 2D array. Each row holds the maximum amount of income  that can be taxed at its tax rate (decimal)
    private double taxableIncome; // The amount that is eligible to be taxed by the federal income tax. 

    public HeadOfHouseholdFiler(double income){
        taxableIncome = Math.max(0, income - STANDARD_DEDUCTION);
        taxBrackets = new double [][]
        {{17700, 0.10,}, {49750, 0.12}, {38250, 0.22}, {96050, 0.24}, {54450, 0.32}, 
        {384400, 0.35}, {Math.max(0, taxableIncome - 640600), 0.37}};
    }

    @Override
    public double calculateTax(double income){
        double federalTax = 0; 

        // If there's no taxable income, then federal income tax is automatically 0. Just add the social security and medicare taxes to get final tax.
        if (taxableIncome == 0){
            return (income * MEDICARE) + (Math.min(income, 184500) * SOCIAL_SECURITY);
        }

        // This loop calculates the progressive federal tax. 
        for (int i = 0; i < taxBrackets.length; i++){
            if (taxableIncome - taxBrackets[i][0] > 0){
                federalTax += taxBrackets[i][0] * taxBrackets[i][1];
                taxableIncome -= taxBrackets[i][0];
            }
            else{
                federalTax += (taxableIncome * taxBrackets[i][1]);
                break;
            }
        }

        return federalTax + (income * MEDICARE) + (Math.min(income, 184500) * SOCIAL_SECURITY);
    }
}

class QualifyingSurvivingSpouseFiler implements TaxCalculator {
    private static final double STANDARD_DEDUCTION = 32200; // Deductible used for calculating taxable income. 
    private double taxBrackets[][]; // 2D array. Each row holds the maximum amount of income  that can be taxed at its tax rate (decimal).
    private double taxableIncome; // The amount that is eligible to be taxed by the federal income tax. 

    // Constructor initalizes the tax brackets unique to the filing status and also calculates taxable income. 
    public QualifyingSurvivingSpouseFiler(double income){
        taxableIncome = Math.max(0, income - STANDARD_DEDUCTION);
        taxBrackets = new double [][]
        {{24800, 0.10,}, {76000, 0.12}, {110600, 0.22}, {192150, 0.24}, {108900, 0.32}, 
        {256250, 0.35}, {Math.max(0, taxableIncome - 768700), 0.37}};
    }

    @Override
    public double calculateTax(double income){
        double federalTax = 0; 

        // If there's no taxable income, then federal income tax is automatically 0. Just add the social security and medicare taxes to get final tax.
        if (taxableIncome == 0){
            return (income * MEDICARE) + (Math.min(income, 184500) * SOCIAL_SECURITY);
        }

        // This loop calculates the progressive federal tax. 
        for (int i = 0; i < taxBrackets.length; i++){
            if (taxableIncome - taxBrackets[i][0] > 0){
                federalTax += taxBrackets[i][0] * taxBrackets[i][1];
                taxableIncome -= taxBrackets[i][0];
            }
            else{
                federalTax += (taxableIncome * taxBrackets[i][1]);
                break;
            }
        }

        return federalTax + (income * MEDICARE) + (Math.min(income, 184500) * SOCIAL_SECURITY);
    }

}
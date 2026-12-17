import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        
        //Creating Scanner io Object name for input
        Scanner io = new Scanner(System.in);
        
        //Inputing the Employee Information 
        System.out.print("Enter Employee Name: ");
        String employeeName = io.nextLine();
        
        System.out.print("Enter Rendered Hours: ");
        double renderedHours = io.nextDouble();
        
        System.out.print("Enter Rate per Hour: ");
        double ratePerHour = io.nextDouble();
        
        System.out.print("Enter SSS: ");
        double sss = io.nextDouble();
        
        System.out.print("Enter PhilHealth: ");
        double philHealth= io.nextDouble();
        
        System.out.print("Enter Loans: ");
        double loans = io.nextDouble();
        
        // Tax Computation 
        double grossSalary = renderedHours * ratePerHour;
        double tax = grossSalary * 0.10; // 10% 
        
        // Total Deductions
        double totalDeductions = sss + philHealth + loans + tax;
        
        // Net Salary Computation 
        double netSalary = grossSalary - totalDeductions;
        
        // Displaying Payslip and Employee Information 
        System.out.println("===========PAYSLIP==========");
        System.out.println("");
        System.out.println("====EMPLOYEE INFORMATION====");
        System.out.println("Employee Name: " + employeeName);
        System.out.println("Rendered Hours:Php " + renderedHours);
        System.out.println("Rate per Hour: Php " + ratePerHour);
        System.out.println("Gross Salary: Php " + grossSalary);
        System.out.println("");
        System.out.println("=========DEDUCTIONS=========");
        System.out.println("SSS: Php " + sss);
        System.out.println("PhilHealth: Php " + philHealth);
        System.out.println("Loans: Php " + loans);
        System.out.println("Total Deductions: Php " + totalDeductions);
        System.out.println("");
        System.out.println("=========NET SALARY=========");
        System.out.println("Php. " + netSalary);
        
        io.close(); // Closing the scanner io Object 
        
    }
}

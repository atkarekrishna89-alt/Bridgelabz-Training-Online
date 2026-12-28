import java.util.Scanner;
public class Bonus{
    public static void main(String [] args){
        Scanner sc = new Scanner(System.in);
        double [][] employeeData = new double [10][2];
        System.out.print("Enter the employee data: ");
        for(int i=0;i<employeeData.length;i++){
            System.out.println("Employee " + (i + 1) + ":");
            System.out.println("Enter employee salary : ");
            double oldsalary = sc.nextDouble();

            System.out.println("Enter employee years of service : ");
            double years = sc.nextDouble();

            if(oldsalary<0 || years<0){
                System.out.print("Invalid salary and years");
                i--;
                continue;
            }
            employeeData[i][0] = oldsalary;
            employeeData[i][1] = years;
        
        }
        sc.close();
        double totalOldSalary =0;
        double totalBonus = 0;
        double totalNewSalary=0;

        double[][] result= new double[10][2];
        double bonus =0;
        double newsalary=0;
        double rate=0;
        for(int i =0;i<result.length;i++){
            double old = employeeData[i][0];
            double year = employeeData[i][1];

            if(year>5){
                rate=0.05;
            }else{
                rate=0.02;
            }

            bonus = old*rate;
            newsalary = old+ bonus;
            
            result[i][0] = bonus;
            result[i][1] = newsalary;

            totalOldSalary +=old;
            totalBonus += bonus;
            totalNewSalary+=newsalary;
        }

        
        System.out.print("Employees bonus amount and new salary: ");
        for(int  i=0;i<result.length;i++){
            System.out.println("Employee " + (i + 1) + ":");
             System.out.println("Employee bonus amount: "+result[i][0]);
             System.out.println("Employee New salary: "+result[i][1]);
        }

        System.out.print("The total bonus payout for the employess will be "+totalBonus+" where as there total old salary will be "+totalOldSalary+" and new salary will be "+totalNewSalary);
        
    }
}
import java.util.Scanner;
public class practical1 {
    public static void main(String[] args){
        double baseTax=0;
        double totalTax=0;
        double income=0;
        double netIncome=0;
        double cess=0;

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter your income: ");
        income=sc.nextDouble();

        sc.close();
        
        if(income<=300000){
            baseTax=0;
        }
        else if(income>300000 && income<=700000){
            baseTax=(income-300000)*0.05;
        }
        else if(income>700000 && income<=1200000){
            baseTax=20000+(income-700000)*0.1;

        }else{
            baseTax=70000+(income-1200000)*0.15;
        }

        cess = baseTax*0.04;
        totalTax=baseTax+cess;

        netIncome=income-totalTax;
    
        System.out.println("Base tax: "+baseTax);
        System.out.println("Cess: "+cess);
        System.out.println("Total tax: "+totalTax);
        System.out.println("Net Income: "+netIncome);
        
    }

}

import java.util.Scanner;
public class practical5 {
    public static void main(String[] args){
        Scanner sc =new Scanner(System.in);

        System.out.print("Enter Credit Score: ");
        int score=sc.nextInt();

        System.out.print("Enter Annual Income: ");
        int income= sc.nextInt();

        System.out.print("Enter Debt Ratio: ");
        int debt= sc.nextInt();

        sc.close();

        if(score<600){
            System.out.print("Loan is Rejected");
        }
        else if(score>600 && score<=749){
            if(debt<=35 && income>=400000){
                System.out.print("Loan is Approved (Prime 11.5 %)");
            }
        }
        else{
            if(debt<=40){
                System.out.print("Loan is Approved (Prime 9.0 %) ");
            }
        }
    }
}

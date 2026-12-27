import java.util.Scanner;
public class Harshad {
    public static void main(String[] args){
        Scanner sc= new Scanner(System.in);
        System.out.print("Enter the number: ");
        int num = sc.nextInt();
        sc.close();

        int sum =0;
        int number =num;

        while (number != 0){
            int digit = number%10;
            sum+=digit;
            number /=10;
        }

        if(num%sum==0){
            System.out.println(num+" is the Harshad number");
        }
        else
            {
                System.out.println(num+" is not Harshad number");
            }
        }
}

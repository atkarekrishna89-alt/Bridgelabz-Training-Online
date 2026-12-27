import java.util.Scanner;
public class PowerWhile {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number and power: ");
        int num = sc.nextInt();
        int power=sc.nextInt();

        sc.close();
        int result= 1;
        int count =0;

        while(count < power){
            result *= num;
            count++;
        }
        System.out.print("The result of "+num+" to the power of "+power+" is "+result);
    }
}

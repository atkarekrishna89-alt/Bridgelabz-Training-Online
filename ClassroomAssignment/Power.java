import java.util.Scanner;
public class Power {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number and power: ");
        int num = sc.nextInt();
        int power=sc.nextInt();

        sc.close();
        int result= 1;

        for(int i=0;i<power;i++){
            result *= num;
        }
        System.out.print("The result of "+num+" to the power of "+power+" is "+result);
    }
}

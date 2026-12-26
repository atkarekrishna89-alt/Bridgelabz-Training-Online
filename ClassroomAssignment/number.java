import java.util.Scanner;
public class number {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enteer the number: ");
        int num = sc.nextInt();

        if(num % 5 ==0){
            System.out.print("The number "+num+" is divisible by 5");
        }
        else{
            System.out.print("The number "+num+" is not divisible by 5");
        }
    }
}
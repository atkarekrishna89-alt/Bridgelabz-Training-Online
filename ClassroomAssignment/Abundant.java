import java.util.Scanner;
public class Abundant {
    public static void main(String[] args){
        Scanner sc= new Scanner(System.in);
        System.out.print("Enter the number :");
        int num = sc.nextInt();
        sc.close();

        int sum=0;
        for(int i=1;i<=num;i++){
            if(num % i ==0){
                sum+=i;
            }
        }

        if(sum>num){
            System.out.print(num+" is the Abunbant number");
        }
        else{
            System.out.print(num+" is not Abunbant number");
        }
    }
}

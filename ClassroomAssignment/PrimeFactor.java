import java.util.Scanner;
public class PrimeFactor{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number: ");
        long num = sc.nextLong();

        for(long i =2;i<=num;i++){
            while(num % i ==0){
                System.out.print( i+" ");
                num=num/i;
            }
        }
    }
}

import java.util.Scanner;

public class CheckPrime {
   public static void main(String[] args){
    Scanner sc = new Scanner(System.in);
    System.out.print("Enter the number to check: ");
    int num = sc.nextInt();
    sc.close();

    boolean isPrime = false;

    for(int i=2;i<num/2;i++){
        if(num%i!=0){
            break;
            
        }else{
            isPrime=true;
        }
    }
    if(isPrime){
        System.out.println("The number is Prime");

    }else{
        System.out.println("The number is not Prime");
    }
   } 
}

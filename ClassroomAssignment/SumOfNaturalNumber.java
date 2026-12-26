import java.util.Scanner;

public class SumOfNaturalNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number: ");
        int n  = sc.nextInt();
        sc.close();

        int totalsum = n*(n+1)/2;
        int sum =0;


        while(n !=0){
         sum+=n;
         n--;   
        }

        if(sum==totalsum){
            System.out.print("The total of number is "+totalsum);
        }
    }
}

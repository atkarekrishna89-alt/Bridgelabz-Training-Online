
import java.util.Scanner;

public class EvenOddNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int number = sc.nextInt();

        int even =0;
        int odd=0;

        for(int i=1;i<=number;i++){
            if(i % 2 ==0){
                even++;
            }else{
                odd++;
            }
        }

        System.out.print("The numbers from 1 to "+number+" contains "+even+" even numbers and "+odd+" odd numbers");
        sc.close();
    }
}

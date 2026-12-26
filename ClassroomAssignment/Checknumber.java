import java.util.Scanner;
public class Checknumber {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number: ");
        int num = sc.nextInt();
        sc.close();

        if( num == 0){
            System.out.print("the number is zero");
        }else if (num <0){
            System.out.print("the number is negative");
        }else{
            System.out.print("the number is positive");
        }
    }
}

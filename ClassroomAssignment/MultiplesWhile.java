import java.util.Scanner;

public class MultiplesWhile {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int number = sc.nextInt();

        if(number<0 || number>100){
            System.out.println("Invalid number");
        }
        else{
            int count=100;
        while(count>=1){
            if(count % number ==0){
                System.out.print(count+" ");
            }
            count--;
        }
}
        
        sc.close();
    }
}


import java.util.Scanner;

public class RocketLaunch {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the counter to start from : ");
        int num = sc.nextInt();
        sc.close();

        
        for (int i=num;i>=1;i--){
            System.out.println("The count is "+num);
            num--;
        }
        System.out.println(" Rocket Launched ! ");
    }
}

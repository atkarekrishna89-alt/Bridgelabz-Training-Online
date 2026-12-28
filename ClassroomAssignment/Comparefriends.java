import java.util.Scanner;
public class Comparefriends {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the no of friends: ");
        int n = sc.nextInt();
        if(n==0 || n<0){
            System.out.print("Invalid number");
            return;
        }
        int [] age = new int[n];
        int [] height = new int[n];

        System.out.print("Enter the details: ");
        for(int i=0;i<n;i++){
            System.out.print("Enter the age: ");
            age[i] = sc.nextInt();

            System.out.print("Enter the height: ");
            height[i]=sc.nextInt();
        }
        sc.close();
        int smallest=age[0];
        int tallest = height[0];

        for(int i=0;i<n;i++){
            if(age[i]<smallest){
                smallest = age[i];
            }
        }

        for(int i=0;i<n;i++){
            if(height[i]>tallest){
                tallest = height[i];
            }
        }

        System.out.println("The smallest age is "+smallest+" and tallest height is "+tallest);
        
    }
}

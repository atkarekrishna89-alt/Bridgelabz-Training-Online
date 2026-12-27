import java.util.Scanner;
public class Calculator {
    public static void main(String[] args){
        Scanner sc= new Scanner(System.in);
        System.out.print("Enter the number :");
        double a = sc.nextDouble();
        System.out.print("Enter the number :");
        double b = sc.nextDouble();
        System.out.print("Enter the operation :");
        String op = sc.next();
        sc.close();

        switch (op) {
            case "+" :
                System.out.print(a+b);
                break;

            case "-" :
                System.out.print(a-b);
                break;

            case "*" :
                System.out.print(a*b);
                break;

            case "/":
                if (b == 0) {
                    System.out.println("Cannot divide by zero");
                } else {
                    System.out.println(a / b);
                }
                break;

            default:
                System.out.print("Invalid Operation");
                break;
        }
    }
}

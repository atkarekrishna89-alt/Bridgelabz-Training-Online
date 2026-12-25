import java.util.Scanner;
public class practical1{
    public static void main(String [] args){
        Scanner sc= new Scanner(System.in);

        System.out.print("Enter a: ");
        int a = sc.nextInt();

        System.out.print("Enter b: ");
        int b = sc.nextInt();
        System.out.print("Enter c: ");
        int c = sc.nextInt();

        sc.close();

        System.out.println("Coefficients: "+a+","+b+","+c);
        double D= b*b-4*a*c;
        System.out.println("Discriminant: "+D);


        if(D>0){
            double root1 = (-b + Math.sqrt(D)) / (2*a);
            double root2 = (-b - Math.sqrt(D)) / (2*a);
            System.out.print("Two real roots: "+root1+" "+root2);

        }
        else if(D==0){
            double root = -b / (2*a);
            System.out.print("One repeated root: "+root);

        }else{
            System.out.print("No real roots");
        }


    }

}
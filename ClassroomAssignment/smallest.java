import java.util.Scanner;
public class smallest {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the first second and thrid number: ");
        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();
        sc.close();
        int smallest=0;
        if( a<=b && a<=c ){
            smallest = a;
        }else if(b<=a && b<=c){
            smallest=b;
        }else{
            smallest=c;
        }

        System.out.print("Smallest number in "+a+" "+b+" "+c+" is "+smallest);
    }
}
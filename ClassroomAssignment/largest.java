import java.util.Scanner;
public class largest {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the first second and thrid number: ");
        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();
        sc.close();
        int largest=0;
        if( a>=b && a>=c ){
            largest = a;
        }else if(b>=a && b>=c){
            largest=b;
        }else{
            largest=c;
        }

        System.out.print("Largest number in "+a+" "+b+" "+c+" is "+largest);
    }
}
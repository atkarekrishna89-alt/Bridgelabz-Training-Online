import java.util.Scanner;
public class practical9 {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter the temperature in Celsius: ");

        double temp=sc.nextDouble();

        double farenheit = temp*9.0/5.0+32.0;
        
        System.out.println("Celsius: "+temp+" C");
        System.out.println("Farenheit: "+farenheit+" F");
        if(temp>37.5){
            System.out.print("Status: Fever Alert");

        }else{
            System.out.print("Status: Normal Reading");
        }
    }
}

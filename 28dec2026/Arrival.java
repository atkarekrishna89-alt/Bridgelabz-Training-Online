
import java.util.Scanner;
public class Arrival {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Departure time (24 HR clock): ");
        System.out.print("Enter hours and minutes");
        int hour = sc.nextInt();
        int minute = sc.nextInt();

        System.out.print("Enter the duration of the journey: ");
        int duration =sc.nextInt();

        sc.close();

        double totalminutes = (hour * 60 +minute)+duration;

        double wrapdays = totalminutes /1440;

        double remaining = totalminutes%1440;

        double Arrivalh = remaining/60;
        double Arrivalm = remaining%60;

        System.out.print("Arrival Time : "+(int)Arrivalh+" : "+(int)Arrivalm+" (+"+(int)wrapdays+" )");
    }
}
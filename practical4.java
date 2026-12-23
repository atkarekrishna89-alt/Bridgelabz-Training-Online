import java.util.Scanner;
public class practical4{
    public static void main(String [] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the Season: ");
        char season = sc.next().charAt(0);
        System.out.print("Temperature: ");
        double temp=sc.nextDouble();
        sc.close();

        System.out.println("Season: "+season+" |Room Temp: "+temp+" C");
        if(season=='W'||season=='w'){
            if(temp<16){
                System.out.print("High Heat");
            } else if (temp>16 && temp<22) {
                System.out.print("Eco Heat");
            }else{
                System.out.print("Fan Only ");
            }

        }else if(season=='S'||season=='s'){
            if(temp>28){
                System.out.print("High Cool");
            } else if (temp>23 && temp<28) {
                System.out.print("Eco Cool ");
            }else{
                System.out.print("Fan Only ");
            }
        }
        else{
            System.out.print("Invalid Season");
        }
    }
}
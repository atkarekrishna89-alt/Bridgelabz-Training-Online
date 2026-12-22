import java.util.Scanner;
public class practical4 {
    public static void main(String[] args){

        int hour=0;
        int minutes=0;
        Scanner sc =new Scanner(System.in);
       
       System.out.print("Enter hour: ");
       hour=sc.nextInt();

       System.out.print("Enter Minutes: ");
       minutes=sc.nextInt();

       sc.close();
       double hourangle=0;
        hourangle=(hour % 12)* 30 +minutes*0.5;

        double minuteangle=0;
        minuteangle=minutes*6;

        double smallangle= Math.abs(hourangle-minuteangle);

        if (smallangle>180){
            smallangle=360-smallangle;
        }

        System.out.println("Smaller hand angle at "+hour+":"+minutes+" -> "+smallangle+" degrees");
        
    }
}

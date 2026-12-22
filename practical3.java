import java.util.Scanner;
public class practical3 {
    public static void main(String[] args){

        Scanner sc= new Scanner(System.in);
        int day ;
        int month;
        int year;
        int maxdays=0;

        System.out.print("Enter Day: ");
        day=sc.nextInt();
        System.out.print("Enter Month: ");
        month=sc.nextInt();
        System.out.print("Enter Year: ");
        year=sc.nextInt();

        sc.close();
        
        boolean leapYear = (year % 400 == 0) || (year % 4 == 0 && year % 100 != 0);

        if (month==2){
            if(leapYear == true){
                maxdays=29;
            }
            else{
                maxdays=28;
            }
        }
        else if(month==4||month==6||month==9||month==11){
            maxdays=30;
        }
        else{
            maxdays=31;
        }

        if(day < maxdays){
            day++;
        }
        else{
            day=1;
            month++;

            if(month>12){
                month=1;
                year++;
            }
        }

        System.out.print("Date : "+ day +"-"+month+"-"+year);


    }
}

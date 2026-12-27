import java.util.Scanner;

public class LeapYear {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the year: ");
        int year = sc.nextInt();

        sc.close();
        
        boolean leapYear = (year % 400 == 0) || (year % 4 == 0 && year % 100 != 0);
        if(year <= 1582){
            System.out.print("Invalid year");
            
        }else if(leapYear){
            System.out.print("Year is Leap Year");
        }
        else{
            System.out.print("Year is not Leap Year");
        }
    }
}


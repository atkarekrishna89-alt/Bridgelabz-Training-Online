import java.util.Scanner;

public class LeapYear1 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the year: ");
        int year = sc.nextInt();

        sc.close();
        
       
        if(year <= 1582){
            System.out.print("Invalid year");
            
        }else if((year % 400 == 0) || (year % 4 == 0 && year % 100 != 0)){
            System.out.print("Year is Leap Year");
        }
        else{
            System.out.print("Year is not Leap Year");
        }
    }
}
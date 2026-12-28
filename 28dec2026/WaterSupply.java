import java.util.Scanner;

public class WaterSupply{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the usage:- ");
        double usage = sc.nextInt();

        sc.close();

        double charges = 0;
        if(usage <= 0){
            charges = 0;
        }
        else if(usage<=20){
            charges = usage*15;
        }else if(usage<=50){
            charges = (20*15)+((usage-20)*28);
        }else{
            charges = (20*15)+(30*28)+((usage-50)*42);
        }

        double finalbill = charges;

        if(usage >0 && usage <15){
            finalbill = Math.max(0,charges-100);
        }else if(usage>60){
            double levy = charges*0.12;
            finalbill = charges+levy;
        }
        System.out.printf("Usage Charge: Rs %.2f%n", charges);
        System.out.printf("Final Bill: Rs %.2f%n", finalbill);

        sc.close();
    }
}
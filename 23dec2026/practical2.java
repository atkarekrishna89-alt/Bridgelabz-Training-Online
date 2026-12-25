import java.util.Scanner;
public class practical2{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);

        System.out.print("Room type: ");
        char room = sc.next().charAt(0);
        System.out.print("Nights: ");
        int night = sc.nextInt();
        sc.nextLine();
        System.out.print("Peak Season: ");
        String peak = sc.nextLine();
        System.out.print("Weekend: ");
        String week= sc.nextLine();
        System.out.print("Breakfast: ");
        String breakf = sc.nextLine();

        sc.close();
        double roomprice=0;
        if(room=='S'||room=='s'){
            roomprice=2500;
        }else if(room=='D'||room=='d'){
            roomprice=4000;
        }
        else if (room=='U'|| room=='u'){
            roomprice=7000;
        }else{
            System.out.print("Invalid room type");}

        double peakprice=0;
        if(peak.equalsIgnoreCase("yes")){
            peakprice=roomprice*0.25;
        }else{
            peakprice=0;
        }

        double weekend = 0;
        if(peak.equalsIgnoreCase("yes")){
            weekend=500;
        }else{
            weekend=0;
        }

        double breakfare=0;
        if(peak.equalsIgnoreCase("yes")){
            breakfare=350;
        }
        else{
            breakfare=0;
        }

        double totalrate=roomprice+peakprice+weekend+breakfare;

        System.out.println("Nightly Rate: "+totalrate);
        System.out.println(night+"-Night Total: "+(night*totalrate));
    }
}
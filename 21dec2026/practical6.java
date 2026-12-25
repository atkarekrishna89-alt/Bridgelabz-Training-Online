import java.util.Scanner;
public class practical6 {
    public static void main(String [] args){
        Scanner sc= new Scanner(System.in);

        System.out.print("Enter no of loaves: ");
        int loaves=sc.nextInt();

        System.out.print("Enter no of butter buns: ");
        int buns=sc.nextInt();

        sc.close();

        int loavesbill=loaves*40;
        int bunsbill=buns*15;
        int carrybag=5;
        int totalpayable= loavesbill+bunsbill+carrybag;
        System.out.println("-----------------------------------------------");
        System.out.println("                    Receipt                    ");
        System.out.println("-----------------------------------------------");
        System.out.println("Bread Loaves ("+loaves+"X RS 40.00):          "+"Rs "+loavesbill);
        System.out.println("Bread Buns   ("+buns+"X RS 15.00):          "+"Rs "+bunsbill);
        System.out.println("Carry Bag:                            "+"Rs "+carrybag);
        System.out.println("-----------------------------------------------");
        System.out.println("Total Payable:                        "+"Rs "+totalpayable);
        System.out.println("-----------------------------------------------");
    }
}

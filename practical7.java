import java.util.Scanner;
public class practical7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the Distance: ");
        double distance = sc.nextDouble();

        System.out.print("Enter the Mileage: ");
        double mileage = sc.nextDouble();

        System.out.print("Enter the petrol price perlitre: ");
        double petrol = sc.nextDouble();

        System.out.print("No of Friends: ");
        double friends = sc.nextDouble();

        sc.close();

        double fuel = distance / mileage;
        double fuelcost= petrol * fuel;
        double share= fuelcost/friends;

        System.out.println("Fuel Needed: "+fuel+"L");
        System.out.println("Total fuel Cost:   Rs "+fuelcost);
        System.out.println("Share per friend:  Rs "+share);
    }
}

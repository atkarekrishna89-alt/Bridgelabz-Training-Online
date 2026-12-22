import java.util.Scanner;
public class practical2 {
    public static void main(String[] args){
        char zone;
        int weight=0;
        String haz;
        String priority;
        double totalfare=0;
        
        Scanner sc=new Scanner(System.in);

        System.out.print("Enter zone(E/W/N/S): ");
        zone=sc.next().charAt(0);

        System.out.print("Enter weight of cargo: ");
        weight=sc.nextInt();
        
        sc.nextLine();
        System.out.print("Is Hazardous: ");
        haz=sc.nextLine();

        System.out.print("Priority ??: ");
        priority=sc.nextLine();

        sc.close();

        double zonebase=0;
        if(zone=='E' || zone=='e'){
            
            zonebase=weight*18;
        }
        else if(zone=='W' || zone=='w'){
            zonebase=weight*14;
        }
        else if(zone=='N' ||zone=='n'){
            zonebase=weight*12;
        }else{
           zonebase=weight*15;
        }
        
        double heavycharge=0;
        if(weight>50){
            heavycharge=zonebase*0.1;
        }

       

      double hazardescort = 0;

if (haz.equalsIgnoreCase("yes")) {
    hazardescort = 500;
}

totalfare = zonebase + heavycharge + hazardescort;

if (priority.equalsIgnoreCase("yes")) {
    totalfare = totalfare + totalfare * 0.25;
}

System.out.println("Zone base charge: " + zonebase);
System.out.println("Heavy Fee: " + heavycharge);
System.out.println("Hazard escort: " + hazardescort);
System.out.println("Priority total: " + totalfare);
    }
}

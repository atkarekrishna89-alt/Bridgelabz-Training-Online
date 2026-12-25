
public class practical8 {
    public static void main(String[] args){
        System.out.println("Enter no of Eggs collected: "+args[0]);

        int eggs=Integer.parseInt(args[0]);
        int tray = eggs/12;
        int left = eggs%12;
        

        System.out.println("Total Eggs collected: "+eggs);
        System.out.println("total trays(12): "+tray);
        System.out.println("Leftover eggs: "+left);
    }
}

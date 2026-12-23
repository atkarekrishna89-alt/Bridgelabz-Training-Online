import java.util.Scanner;
public class practical3 {
    public static void main(String[] args){
        Scanner sc= new Scanner(System.in);

        System.out.print("Enter Zone 1 coordinates: ");
        int x1 = sc.nextInt();
        int y1 = sc.nextInt();
        int x2= sc.nextInt();
        int y2 = sc.nextInt();

        System.out.print("Enter Zone 2 coordinates: ");
        int x3 = sc.nextInt();
        int y3 = sc.nextInt();
        int x4= sc.nextInt();
        int y4 = sc.nextInt();

        sc.close();

        int width=Math.min(x2,x4) - Math.max(x1,x3);
        int height=Math.min(y2,y4) - Math.max(y1,y3);



        if(width>0 && height>0){
            int overlaparea=width*height;
            System.out.println("Zones Overlap: Yes");
            System.out.println("Overlap Area :"+overlaparea);
        }else{
            System.out.print("Zones Overlap: No");
            System.out.println("Overlap Area :0");
        }



    }
}
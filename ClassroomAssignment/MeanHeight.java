import java.util.Scanner;
public class MeanHeight{
    public static void main(String [] args){
        Scanner sc = new Scanner(System.in);
        
        double [] heights = new double[11];
        int n = heights.length;

        System.out.print("Enter the values: ");
        for(int i=0;i<n;i++){
            heights[i]=sc.nextDouble();
        }
        sc.close();
        double sum=0;
        double mean=0;
        for(int i=0;i<n;i++){
            sum+=heights[i];
        }
        mean = sum/n;
        System.out.println(mean+" is the mean height of the football team");
    }
}
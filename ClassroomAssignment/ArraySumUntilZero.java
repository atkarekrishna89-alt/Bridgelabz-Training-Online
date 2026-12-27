import java.util.Scanner;
public class ArraySumUntilZero {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        double [] arr= new double[10];
        double total=0.0;
        int index=0;
        System.out.print("Enter the elements:- ");
        while(true){
            if(index==10){
                break;
            }
            double input =sc.nextDouble();

            if(input<=0){
                System.out.println("the number is negative");
                break;
            }
            arr[index]=input;
            index++;

        }
        sc.close();
        for(int i =0;i<index;i++){
            total+=arr[i];
            System.out.println(arr[i]+" ");
        }

        System.out.print("Sum of saved elements is "+total);

        
    }
}

import java.util.Scanner;
public class Factors {
    public static void main(String [] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number: ");
        long num = sc.nextLong();
        sc.close();

        int maxFactor=10;
        int [] factor = new int[maxFactor];
        int factorin=0;
        
       
        for(int i=1;i<num;i++){
            if(num % i==0){
                 if(factorin == maxFactor){
                maxFactor=2*maxFactor;
                int [] temp = new int[maxFactor];
                
                for(int j=0;j<factor.length;j++){
                    temp[j]=factor[j];
                }
                factor = temp;
            }
                factor[factorin]=i;
                factorin++;
            }

        }
        System.out.print("Factor of the numbers: ");
        for(int i=0;i<factorin;i++){
            System.out.print(factor[i]+" ");
        }
        
    }
}

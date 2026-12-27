import java.util.Scanner;
public class OddEven {
    public static void main(String [] args){
        Scanner sc= new Scanner(System.in);
        System.out.print("Enter the number: ");
        int num = sc.nextInt();
        sc.close();

        int[] even = new int [num/2+1];
        int[] odd = new int [num/2+1];
        int evenin = 0;
        int oddin=0;
        for(int i=1;i<num;i++){
            if(i % 2==0){
                even[evenin]=i;
                evenin++;
            }else{
                odd[oddin]=i;
                oddin++;
            }
        }

        System.out.println("Even numbers: ");
        for( evenin=0;evenin<even.length;evenin++){
            System.out.print(even[evenin]+" ");
        }
        System.out.println();
        System.out.println("Odd numbers: ");
        for( oddin=0;oddin<odd.length;oddin++){
            System.out.print(odd[oddin]+" ");
        }
    }
}

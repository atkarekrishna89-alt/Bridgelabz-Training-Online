import java.util.Scanner;
public class MagicSquare{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int [][] arr= {
                {8,1,6},
                {3,5,7},
                {4,9,2}
        };
        int n = arr.length;
        System.out.print("Enter target:- ");
        int target = sc.nextInt();
        sc.close();

        boolean valid = true;
        int rowsum = 0;
        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                rowsum = rowsum+arr[i][j];
            }

        }
        rowsum = rowsum/n;
        if(rowsum !=target){
            valid = false;
        }

        int colsum = 0;
        for(int j=0;j<n;j++){
            for(int i=0;i<n;i++){
                colsum = colsum+arr[i][j];
            }
            }
        colsum = colsum/3;
        if(colsum !=target){
            valid = false;
        }

        int primary = 0;
        int secondary = 0;
        for(int i =0;i<n;i++){
            primary+=arr[i][i];
            secondary+=arr[i][n-1-i];
        }
        if(primary!=target || secondary!=target){
            valid = false;
        }

        if(valid){
            System.out.print("Magic Square check: Valid (Target sum :- "+target+" )");
        }else{
            System.out.print("Magic Square check : Invalid");

        }


    }
}
import java.util.Scanner;
public class mdArray {
    public static void main(String[] args){
        Scanner sc= new Scanner(System.in);
        System.out.print("enter the rows size: ");
        int m = sc.nextInt();
        System.out.print("Enter the column size: ");
        int n= sc.nextInt();

        

        int [][] grid= new int[m][n];
        System.out.print("Enter the values: ");
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                grid[i][j]=sc.nextInt();
            }
        }

        sc.close();

        int [] arr = new int[m*n];
        int index=0;
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                arr[index]=grid[i][j];
                index++;
            }
        }

        System.out.println("2D array: ");
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                System.out.print(grid[i][j]+" ");
            }
            System.out.println();
        }
        
        System.out.println(" 1D Array: ");
        for(int i=0;i<n;i++){
            System.out.print(arr[i]+" ");
        }

    }
}

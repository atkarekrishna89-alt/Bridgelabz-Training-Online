import java.util.List;
import java.util.Arrays;
public class Clockwise{
    public static void main(String [] args){
        int [][] grid={
                {1,2,3},
                {4,5,6},
                {7,8,9}
        };
        //Transpose
        int n = grid.length;
        for ( int i=0;i<n;i++){
            for(int j=i+1;j<n;j++){
                int temp = grid[i][j];
                grid[i][j]=grid[j][i];
                grid[j][i]=temp;
            }
        }
        //Swap 1st and 3 rd column
        for( int i = 0;i<n;i++){
                int left=0;
                int right=n-1;
                while(left<right){
                    int temp = grid[i][left];
                    grid[i][left]=grid[i][right];
                    grid[i][right]=temp;
                    left++;
                    right--;
                }
        }
        System.out.print("Rotated Clockwise: ");
        for( int [] row :grid){
                System.out.println(Arrays.toString(row));
        }
    }
}

public class saddle{
    public static void main(String [] args){
        int [][] grid = {
                {3,7,8},
                {17,16,15},
                {9,11,13}
        };
        findSaddlePoint(grid);
    }
    public static void findSaddlePoint(int [][] grid){
        boolean found = false;
        int n = grid.length;
        int cols = grid[0].length;
        for(int i =0;i<n;i++){
            int rowMin = grid[i][0];
            int minCol = 0;

            for(int j=1;j<cols;j++){
                if(grid[i][j] < rowMin){
                    rowMin = grid[i][j];
                    minCol=j;
                }
            }

            boolean issaddle = true;
            for(int k=0;k<n;k++){
                if(grid[k][minCol] > rowMin){
                    issaddle = false;
                    break;
                }
            }

            if(issaddle){
                System.out.println("Saddle Point "+rowMin+" at (Row "+(i+1)+" , Col "+(minCol+1)+" )");
                found=true;

            }



        }
    }
}

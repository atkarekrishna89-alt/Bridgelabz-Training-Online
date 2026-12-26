public class MatrixMultiplication {
    public static void main(String[] args){
        int [][] arr = {
                {1, 2},
                {3, 4}
        };

        int [][] arr1 = {
                {5,6},
                {7,8}
        };
        int n = arr.length;
        int [][] result  = new int[n][n];

        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                for(int k=0;k<n;k++){
                    result[i][j] +=arr[i][k] * arr1[k][j];
                }
            }
        }

        for(int i =0;i<n;i++){
            for(int j=0;j<n;j++){
                System.out.print(result[i][j] + " ");
            }
            System.out.println();
        }
    }
}
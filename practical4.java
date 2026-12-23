public class practical4{
    public static void main(String [] args) {
        int[][] arr = {
                {35,41,23},
                {67,45,77},
                {45,98,65}
        };

        int n = arr.length;
        int primary = 0;
        int secondary = 0;

        for (int i = 0; i < n; i++) {
            primary += arr[i][i];
            secondary += arr[i][n - 1 - i];
        }
        System.out.println("Primary diagonal sum: "+primary);
        System.out.println("Secondary diagonal sum: "+secondary);
    }
}
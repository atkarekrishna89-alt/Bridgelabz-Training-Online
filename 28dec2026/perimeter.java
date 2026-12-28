public class perimeter{
    public static void main(String[] args) {
        int[][] grid = {
                {1, 2, 3, 4},
                {5, 6, 7, 8},
                {9, 10, 11, 12}
        };

        int rows = grid.length;
        int cols = grid[0].length;

        int outer = 0;
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                if (i == 0 || i == rows - 1 || j == 0 || j == cols - 1) {
                    outer += grid[i][j];
                }
            }
        }
        int inner = 0;
        for (int i = 1; i < rows-1; i++) {
            for (int j = 1; j < cols-1; j++) {
                inner += grid[i][j];
            }
        }

        System.out.println("Outer perimeter: " + outer);
        System.out.println("Inner perimeter: " + inner);
    }

}
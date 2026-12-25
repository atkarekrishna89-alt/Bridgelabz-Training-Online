
public class GridCleaner {
    public static void main(String[] args) {

        int arr[][] = {
                {1, 1, 1},
                {1, 0, 1},
                {1, 1, 1}
        };

        boolean row[] = new boolean[3];
        boolean col[] = new boolean[3];

        // First Pass: Find original zeros

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {

                if (arr[i][j] == 0) {
                    row[i] = true;
                    col[j] = true;
                }
            }
        }

        // Second Pass: Make rows and columns zero

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {

                if (row[i] || col[j]) {
                    arr[i][j] = 0;
                }
            }
        }

        // Print updated grid

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.print(arr[i][j] + " ");
            }
            System.out.println();
        }
    }
}

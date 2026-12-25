
import java.util.Scanner;
import java.util.ArrayList;

public class practical5 {

    public static void main(String[] args) {

        int arr[] = {10, 20, 30, 40, 50, 60};

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the no of shifts: ");
        int k = sc.nextInt();

        int n = arr.length;
        k = k % n;

        ArrayList<Integer> arr1 = new ArrayList<>();

        for (int i = k; i < n; i++) {
            arr1.add(arr[i]);
        }

        for (int i = 0; i < k; i++) {
            arr1.add(arr[i]);
        }

        System.out.println(arr1);

        sc.close();
    }
}

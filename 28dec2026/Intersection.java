import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Intersection {
    public static void main(String[] args) {
        int[] shelfA = {10, 20, 20, 30, 50};
        int[] shelfB = {20, 30, 30, 40, 50};

        // Ensure both arrays are sorted
        Arrays.sort(shelfA);
        Arrays.sort(shelfB);

        List<Integer> sharedCodes = new ArrayList<>();
        int i = 0, j = 0;

        while (i < shelfA.length && j < shelfB.length) {
            if (shelfA[i] == shelfB[j]) {
                // Add only if sharedCodes is empty or the last added element is different
                if (sharedCodes.isEmpty() || sharedCodes.get(sharedCodes.size() - 1) != shelfA[i]) {
                    sharedCodes.add(shelfA[i]);
                }
                i++;
                j++;
            } else if (shelfA[i] < shelfB[j]) {
                i++;
            } else {
                j++;
            }
        }

        System.out.println("Unique Shared Codes: " + sharedCodes);
    }
}

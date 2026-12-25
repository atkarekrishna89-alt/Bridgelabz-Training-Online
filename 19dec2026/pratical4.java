
public class pratical4 {
    public static void main(String[] args) {

        int[] tags = {3, 1, 3, 2, 1, 3, 4};

        // Track already counted positions
        boolean[] visited = new boolean[tags.length];

        // Outer loop
        for (int i = 0; i < tags.length; i++) {

            // Skip already visited positions
            if (visited[i]) {
                continue;
            }

            int count = 0;

            // Inner loop to count occurrences
            for (int j = 0; j < tags.length; j++) {

                if (tags[i] == tags[j]) {
                    count++;
                    visited[j] = true;
                }
            }

            // Print result
            System.out.println(tags[i] + " -> " + count + " player(s)");
        }
    }
}

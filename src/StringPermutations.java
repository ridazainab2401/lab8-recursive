import java.util.*;

/**
 * StringPermutations
 * ---------------------
 * A Java program that generates all permutations of a given string using
 * both recursive and non-recursive approaches.
 *
 * Features:
 * 1. Recursive and iterative (non-recursive) permutation generation.
 * 2. Option to include or exclude duplicate permutations.
 * 3. Handles invalid or empty string inputs gracefully.
 */
public class StringPermutations {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a string to generate its permutations: ");
        String input = scanner.nextLine().trim();

        if (input.isEmpty()) {
            System.out.println("❌ Error: Input string cannot be empty.");
            return;
        }

        System.out.print("Include duplicate permutations? (true/false): ");
        boolean includeDuplicates = Boolean.parseBoolean(scanner.nextLine().trim());

        System.out.print("Use recursive approach? (true/false): ");
        boolean useRecursive = Boolean.parseBoolean(scanner.nextLine().trim());

        long startTime = System.nanoTime();
        List<String> permutations;

        if (useRecursive) {
            permutations = generatePermutationsRecursive(input, includeDuplicates);
        } else {
            permutations = generatePermutationsIterative(input, includeDuplicates);
        }
        long endTime = System.nanoTime();

        // Display results
        System.out.println("\nTotal permutations generated: " + permutations.size());
        for (String perm : permutations) {
            System.out.println(perm);
        }

        System.out.printf("\nExecution Time: %.4f ms%n", (endTime - startTime) / 1_000_000.0);

        scanner.close();
    }


    // =============== Recursive Permutation Method ===============


    /**
     * Generates all permutations of a given string using recursion.
     *
     * @param str               Input string.
     * @param includeDuplicates Whether to include duplicates.
     * @return List of all permutations.
     *
     * Time Complexity: O(n!) where n is the length of the string.
     * Space Complexity: O(n) recursion stack.
     */
    public static List<String> generatePermutationsRecursive(String str, boolean includeDuplicates) {
        List<String> result = new ArrayList<>();
        char[] chars = str.toCharArray();
        permute(chars, 0, result);

        if (!includeDuplicates) {
            // Remove duplicates using LinkedHashSet (preserves order)
            result = new ArrayList<>(new LinkedHashSet<>(result));
        }

        return result;
    }

    /**
     * Recursive helper method to generate permutations by swapping characters.
     */
    private static void permute(char[] chars, int index, List<String> result) {
        if (index == chars.length - 1) {
            result.add(new String(chars));
            return;
        }

        for (int i = index; i < chars.length; i++) {
            swap(chars, index, i);
            permute(chars, index + 1, result);
            swap(chars, index, i); // backtrack
        }
    }

    // Utility function to swap characters in a char array
    private static void swap(char[] chars, int i, int j) {
        char temp = chars[i];
        chars[i] = chars[j];
        chars[j] = temp;
    }


    // ============== Non-Recursive (Iterative) Method ============


    /**
     * Generates all permutations of a string iteratively using
     * lexicographic ordering (next permutation algorithm).
     *
     * @param str               Input string.
     * @param includeDuplicates Whether to include duplicates.
     * @return List of all permutations.
     *
     * Time Complexity: O(n! × n)
     * Space Complexity: O(n)
     */
    public static List<String> generatePermutationsIterative(String str, boolean includeDuplicates) {
        List<String> result = new ArrayList<>();

        char[] chars = str.toCharArray();
        Arrays.sort(chars); // start from lexicographically smallest

        do {
            result.add(new String(chars));
        } while (nextPermutation(chars));

        if (!includeDuplicates) {
            result = new ArrayList<>(new LinkedHashSet<>(result));
        }

        return result;
    }

    /**
     * Generates the next lexicographic permutation of the array.
     * Returns false if it is the last permutation.
     */
    private static boolean nextPermutation(char[] chars) {
        int i = chars.length - 2;
        while (i >= 0 && chars[i] >= chars[i + 1]) {
            i--;
        }

        if (i < 0) return false;

        int j = chars.length - 1;
        while (chars[j] <= chars[i]) {
            j--;
        }

        swap(chars, i, j);
        reverse(chars, i + 1, chars.length - 1);
        return true;
    }

    // Reverse a portion of the array
    private static void reverse(char[] chars, int start, int end) {
        while (start < end) {
            swap(chars, start++, end--);
        }
    }
}

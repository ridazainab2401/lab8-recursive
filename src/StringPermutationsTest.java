import org.junit.jupiter.api.*;
import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * JUnit Test Cases for StringPermutations
 * ---------------------------------------
 * Covers:
 *  - Base case (empty string)
 *  - Recursive step correctness
 *  - Duplicate inclusion/exclusion
 *  - Small input correctness
 *  - Large input performance check
 */
public class StringPermutationsTest {

    @Test
    void testEmptyString() {
        List<String> result = StringPermutations.generatePermutationsRecursive("", true);
        assertTrue(result.isEmpty(), "Empty string should return empty list.");
    }

    @Test
    void testSingleCharacter() {
        List<String> result = StringPermutations.generatePermutationsRecursive("A", true);
        assertEquals(List.of("A"), result, "Single character should return itself.");
    }

    @Test
    void testTwoCharacters() {
        List<String> result = StringPermutations.generatePermutationsRecursive("AB", true);
        assertTrue(result.contains("AB") && result.contains("BA"), "AB and BA should both appear.");
    }

    @Test
    void testDuplicateHandling_ExcludeDuplicates() {
        List<String> result = StringPermutations.generatePermutationsRecursive("AAB", false);
        assertEquals(3, result.size(), "Duplicate permutations should be excluded (AAB, ABA, BAA).");
    }

    @Test
    void testDuplicateHandling_IncludeDuplicates() {
        List<String> result = StringPermutations.generatePermutationsRecursive("AAB", true);
        assertEquals(6, result.size(), "Duplicate permutations should be included (6 total).");
    }

    @Test
    void testRecursiveAndIterativeEquivalence() {
        List<String> recursive = StringPermutations.generatePermutationsRecursive("ABC", false);
        List<String> iterative = StringPermutations.generatePermutationsIterative("ABC", false);

        assertEquals(new HashSet<>(recursive), new HashSet<>(iterative),
                "Both recursive and iterative methods should generate the same unique set.");
    }

    @Test
    void testPerformanceLargeInput() {
        long start = System.nanoTime();
        List<String> result = StringPermutations.generatePermutationsRecursive("ABCD", false);
        long duration = System.nanoTime() - start;

        assertEquals(24, result.size(), "ABCD should produce 4! = 24 permutations.");
        assertTrue(duration < 500_000_000, "Recursive method should finish within 0.5s for small input.");
    }
}

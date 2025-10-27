import org.junit.jupiter.api.*;
import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

class PermutationsTest {
    @Test
    void testSimpleStringNoDuplicates() {
        List<String> result = Permutations.permutations("ABC", true);

        // 6 perms because 3!
        assertEquals(6, result.size(), "expected 6 permutations");

        Set<String> expected = new HashSet<>(Arrays.asList(
                "ABC", "ACB", "BAC", "BCA", "CBA", "CAB"
        ));
        assertTrue(result.containsAll(expected), "expected all 6 given permutations");
    }

    @Test
    void testDuplicateRemoval() {
        List<String> result = Permutations.permutations("AAB", false);

        Set<String> expected = new HashSet<>(Arrays.asList("AAB", "ABA", "BAA"));
        assertEquals(expected.size(), result.size(), "expected 3 unique permutations");
        assertTrue(result.containsAll(expected), "should contain all unique permutations only");
    }

    @Test
    void testIncludeDuplicates() {
        List<String> result = Permutations.permutations("AAB", true);

        assertEquals(6, result.size(), "expected 6 total permutations including duplicates");
        assertTrue(result.contains("AAB"));
        assertTrue(result.contains("ABA"));
        assertTrue(result.contains("BAA"));
        // remaining 3 are same
    }

    @Test
    void testSingleCharacter() {
        List<String> result = Permutations.permutations("X", false);
        assertEquals(1, result.size(), "expected permutation");
        assertEquals("X", result.get(0));
    }

    @Test
    void testEmptyString() {
        List<String> result = Permutations.permutations("", false);
        assertTrue(result.isEmpty(), "Empty input should return empty list");
    }

    @Test
    void testNullInput() {
        List<String> result = Permutations.permutations(null, false);
        assertTrue(result.isEmpty(), "empty list returned");
    }
}

package recursion;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.io.File;
import java.util.*;

public class RecursiveTests {

    @Test
    void testFileSearchFound() {
        List<String> found = new ArrayList<>();
        File directory = new File(System.getProperty("user.dir"));
        RecursiveFileSearchTestHelper.searchFiles(directory, "RecursiveFileSearch.java", true, found);
        assertFalse(found.isEmpty(), "File should exist in current directory.");
    }

    @Test
    void testPermutationCount() {
        Set<String> result = new HashSet<>();
        RecursiveStringPermutationsTestHelper.generatePermutations("", "abc", result);
        assertEquals(6, result.size(), "3! = 6 permutations expected.");
    }
}

/** Helper classes to test private recursion methods **/
class RecursiveFileSearchTestHelper extends RecursiveFileSearch {}
class RecursiveStringPermutationsTestHelper extends RecursiveStringPermutations {}


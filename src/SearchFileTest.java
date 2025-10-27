import org.junit.jupiter.api.*;
import java.io.File;
import java.io.IOException;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class SearchFileTest {

    private static File root;
    private static File subDir;
    private static File emptyDir;

    @BeforeAll
    static void setup() throws IOException {
        // Create test directory structure
        root = new File("testDir");
        root.mkdir();

        subDir = new File(root, "sub");
        subDir.mkdir();

        // Create files in both directories
        new File(root, "hello.txt").createNewFile();
        new File(root, "data.txt").createNewFile();
        new File(subDir, "HELLO.txt").createNewFile();
        new File(subDir, "image.png").createNewFile();

        // Empty directory
        emptyDir = new File("emptyDir");
        emptyDir.mkdir();
    }

    @AfterAll
    static void cleanup() {
        deleteRecursively(root);
        deleteRecursively(emptyDir);
    }

    private static void deleteRecursively(File file) {
        if (file == null || !file.exists()) return;
        if (file.isDirectory()) {
            for (File child : file.listFiles()) deleteRecursively(child);
        }
        file.delete();
    }

    @Test
    void testCaseInsensitiveSearch() {
        List<String> files = Arrays.asList("hello.txt", "image.png", "missing.docx");
        int count = SearchFile.search(root, files, root.getAbsolutePath(), false);
        assertEquals(3, count, "Should find 3 files (including case-insensitive match)");
    }

    @Test
    void testCaseSensitiveSearch() {
        List<String> files = Arrays.asList("hello.txt", "image.png", "missing.docx");
        int count = SearchFile.search(root, files, root.getAbsolutePath(), true);
        assertEquals(2, count, "Should find 2 files (case-sensitive)");
    }

    @Test
    void testFileDoesntExist() {
        List<String> files = Arrays.asList("fake.txt");
        int count = SearchFile.search(root, files, root.getAbsolutePath(), false);
        assertEquals(0, count, "Should find 0 files");
    }

    @Test
    void testEmptyDirectory() {
        List<String> files = Arrays.asList("hello.txt");
        int count = SearchFile.search(emptyDir, files, emptyDir.getAbsolutePath(), false);
        assertEquals(0, count, "Empty directory should return 0 matches");
    }
}

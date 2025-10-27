

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/**
 * JUnit Test Cases for RecursiveFileSearch
 * ---------------------------------------
 * Covers:
 *  - Base case (empty directory)
 *  - Recursive traversal in nested directories
 *  - Case-sensitive and case-insensitive matching
 *  - Invalid directory handling
 */

public class RecursiveFileSearchTest {

    private File tempDir;

    @BeforeEach
    void setUp() throws IOException {
        // Create a temporary directory for testing
        tempDir = new File(System.getProperty("java.io.tmpdir"), "testDir_" + System.nanoTime());
        assertTrue(tempDir.mkdir(), "Failed to create temporary test directory.");

        // Create subdirectory and test files
        File subDir = new File(tempDir, "sub");
        assertTrue(subDir.mkdir(), "Failed to create subdirectory.");

        createFile(tempDir, "FileOne.txt");
        createFile(subDir, "filetwo.txt");
    }

    // Helper method to create a file with sample content
    private void createFile(File dir, String name) throws IOException {
        File file = new File(dir, name);
        try (FileWriter writer = new FileWriter(file)) {
            writer.write("Sample text for testing");
        }
    }

    @Test
    void testFileFoundInRootDirectory() {
        List<String> results = new ArrayList<>();
        RecursiveFileSearch.searchFile(tempDir, "FileOne.txt", true, results);
        assertEquals(1, results.size(), "Should find one file in root directory.");
    }

    @Test
    void testFileFoundInSubdirectory() {
        List<String> results = new ArrayList<>();
        RecursiveFileSearch.searchFile(tempDir, "filetwo.txt", true, results);
        assertEquals(1, results.size(), "Should find one file in subdirectory.");
    }

    @Test
    void testCaseInsensitiveSearch() {
        List<String> results = new ArrayList<>();
        RecursiveFileSearch.searchFile(tempDir, "fileone.TXT", false, results);
        assertEquals(1, results.size(), "Case-insensitive search should find file.");
    }

    @Test
    void testCaseSensitiveSearchFailsForDifferentCase() {
        List<String> results = new ArrayList<>();
        RecursiveFileSearch.searchFile(tempDir, "fileone.txt", true, results);
        assertTrue(results.isEmpty(), "Case-sensitive search should not find file with different case.");
    }

    @Test
    void testEmptyDirectory() throws IOException {
        File emptyDir = new File(tempDir, "emptyDir");
        assertTrue(emptyDir.mkdir(), "Failed to create empty directory.");

        List<String> results = new ArrayList<>();
        RecursiveFileSearch.searchFile(emptyDir, "anyfile.txt", true, results);
        assertTrue(results.isEmpty(), "No files should be found in empty directory.");
    }

    @Test
    void testInvalidDirectoryHandling() {
        File invalidDir = new File(tempDir, "doesNotExist");
        List<String> results = new ArrayList<>();
        RecursiveFileSearch.searchFile(invalidDir, "file.txt", true, results);
        assertTrue(results.isEmpty(), "Search in invalid directory should return empty result.");
    }
}


import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/**
 * RecursiveFileSearch
 * ---------------------
 * A Java program that recursively searches for one or more files within
 * a given directory and its subdirectories.
 *
 * Features:
 * 1. Prompts the user for directory path, case-sensitivity, and file names.
 * 2. Supports multiple file names in one search.
 * 3. Can perform case-sensitive or case-insensitive searches.
 * 4. Counts the total number of occurrences of each file found.
 */
public class RecursiveFileSearch {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // --- Get Directory Path ---
        System.out.print("Enter the directory path to search in: ");
        String directoryPath = scanner.nextLine().trim();

        File rootDir = new File(directoryPath);
        if (!rootDir.exists() || !rootDir.isDirectory()) {
            System.out.println("❌ Error: The specified path is not a valid directory.");
            return;
        }

        // --- Ask for Case Sensitivity ---
        System.out.print("Do you want the search to be case-sensitive? (true/false): ");
        boolean caseSensitive = Boolean.parseBoolean(scanner.nextLine().trim());

        // --- Get File Names ---
        System.out.print("Enter the file names to search (separated by commas): ");
        String[] fileNames = scanner.nextLine().split(",");

        // --- Perform Search for Each File ---
        for (String fileName : fileNames) {
            fileName = fileName.trim();
            if (fileName.isEmpty()) continue;

            System.out.println("\n🔍 Searching for: " + fileName);
            List<String> foundPaths = new ArrayList<>();
            searchFile(rootDir, fileName, caseSensitive, foundPaths);

            if (foundPaths.isEmpty()) {
                System.out.println("❌ File not found: " + fileName);
            } else {
                System.out.println("✅ Found " + foundPaths.size() + " occurrence(s) of '" + fileName + "':");
                for (String path : foundPaths) {
                    System.out.println("   → " + path);
                }
            }
        }

        scanner.close();
    }

    /**
     * Recursively searches for a file within the given directory.
     *
     * @param dir           The directory to search in.
     * @param targetName    The file name to search for.
     * @param caseSensitive Whether the search should be case-sensitive.
     * @param foundPaths    List to store full paths of found files.
     */
    public static void searchFile(File dir, String targetName, boolean caseSensitive, List<String> foundPaths) {
        File[] files = dir.listFiles();
        if (files == null) return; // Empty or inaccessible directory

        for (File file : files) {
            if (file.isDirectory()) {
                searchFile(file, targetName, caseSensitive, foundPaths);
            } else {
                if (matches(file.getName(), targetName, caseSensitive)) {
                    foundPaths.add(file.getAbsolutePath());
                }
            }
        }
    }

    /**
     * Checks if two filenames match, respecting case sensitivity.
     *
     * @param fileName      The current file name in the directory.
     * @param targetName    The target file name.
     * @param caseSensitive Whether to use case-sensitive comparison.
     * @return True if the names match according to the sensitivity setting.
     */
    public static boolean matches(String fileName, String targetName, boolean caseSensitive) {
        if (caseSensitive) {
            return fileName.equals(targetName);
        } else {
            return fileName.equalsIgnoreCase(targetName);
        }
    }
}

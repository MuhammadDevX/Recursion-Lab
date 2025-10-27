package recursion;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

public class RecursiveFileSearch {

    /**
     * Recursively searches for files with a given name in the directory tree.
     * @param directory the root directory to start the search
     * @param targetFileName the file name to search for
     * @param caseSensitive flag to control case sensitivity
     * @param foundFiles list to store found file paths
     */
    static void searchFiles(File directory, String targetFileName, boolean caseSensitive, List<String> foundFiles) {
        if (directory == null || !directory.exists()) return;

        File[] files = directory.listFiles();
        if (files == null) return;

        for (File file : files) {
            if (file.isDirectory()) {
                searchFiles(file, targetFileName, caseSensitive, foundFiles);
            } else {
                boolean match = caseSensitive ?
                        file.getName().equals(targetFileName) :
                        file.getName().equalsIgnoreCase(targetFileName);
                if (match) foundFiles.add(file.getAbsolutePath());
            }
        }
    }

    public static void main(String[] args) {
        if (args.length < 2) {
            System.out.println("Usage: java RecursiveFileSearch <directory-path> <file-name> [caseSensitive]");
            return;
        }

        String directoryPath = args[0];
        String targetFileName = args[1];
        boolean caseSensitive = args.length >= 3 && args[2].equalsIgnoreCase("true");

        File rootDirectory = new File(directoryPath);
        if (!rootDirectory.exists() || !rootDirectory.isDirectory()) {
            System.out.println("Invalid directory path: " + directoryPath);
            return;
        }

        List<String> foundFiles = new ArrayList<>();
        searchFiles(rootDirectory, targetFileName, caseSensitive, foundFiles);

        if (foundFiles.isEmpty()) {
            System.out.println("File not found.");
        } else {
            System.out.println("Found " + foundFiles.size() + " occurrence(s):");
            foundFiles.forEach(System.out::println);
        }
    }
}

package recursion;

import java.util.*;

public class RecursiveStringPermutations {

    /**
     * Recursively generates all permutations of the given string.
     * @param prefix the fixed part of the permutation
     * @param remaining the remaining characters to permute
     * @param results stores all unique permutations
     */
    static void generatePermutations(String prefix, String remaining, Set<String> results) {
        if (remaining.isEmpty()) {
            results.add(prefix);
            return;
        }

        for (int i = 0; i < remaining.length(); i++) {
            char current = remaining.charAt(i);
            String newPrefix = prefix + current;
            String newRemaining = remaining.substring(0, i) + remaining.substring(i + 1);
            generatePermutations(newPrefix, newRemaining, results);
        }
    }

    /**
     * Entry point for the program. Takes user input and calls the recursive generator.
     */
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String input = scanner.nextLine().trim();

        if (input.isEmpty()) {
            System.out.println("Input string cannot be empty.");
            return;
        }

        System.out.print("Include duplicate permutations? (true/false): ");
        boolean includeDuplicates = scanner.nextBoolean();

        // Using LinkedHashSet to preserve order and prevent duplicates
        Set<String> results = new LinkedHashSet<>();
        generatePermutations("", input, results);

        System.out.println("\nGenerated " + results.size() + " permutation(s):");
        results.forEach(System.out::println);

        scanner.close();
    }
}

import java.util.Scanner; // Read the two input strings from the user.

public class printLongestCommonSubsequence { // Class name matches the requested file name.

    public static String findLCS(String text1, String text2) { // Build and return one longest common subsequence.
        int m=text1.length(); // Store the length of the first string.
        int n=text2.length(); // Store the length of the second string.

        int[][] dp = new int[m+1][n+1]; // Extra row and column represent empty prefixes.

        for (int i=1; i<=m; i++) { // Process prefixes of text1 from shortest to longest.
            for (int j=1; j<=n; j++) { // Process prefixes of text2 from shortest to longest.
                if (text1.charAt(i-1) == text2.charAt(j-1)) { // Check whether the current characters match.
                    dp[i][j] = 1+dp[i-1][j-1]; // Include the matching character and use the previous diagonal answer.
                } else { // If the current characters differ, one of them must be skipped.
                    dp[i][j] = Math.max(dp[i - 1][j], dp[i][j - 1]); // Keep the larger LCS obtained by skipping either character.
                }
            }
        }

        StringBuilder lcs = new StringBuilder(); // Store the LCS characters while backtracking through the table.
        int i=m; // Start backtracking from the bottom-right cell.
        int j=n; // Start backtracking from the bottom-right cell.

        while (i>0 && j>0) { // Continue until one prefix becomes empty.
            if (text1.charAt(i-1) == text2.charAt(j-1)) { // A matching pair must belong to an LCS for this state.
                lcs.append(text1.charAt(i-1)); // Add the matching character; backtracking collects characters in reverse order.
                i--; // Move diagonally up by consuming one character from text1.
                j--; // Move diagonally left by consuming one character from text2.
            } else if (dp[i-1][j] > dp[i][j-1]) { // Check whether the cell above has a strictly larger LCS value.
                i--; // Move up because skipping the current text1 character preserves the better answer.
            } else { // The left cell is at least as good, including when both choices are tied.
                j--; // Move left because skipping the current text2 character preserves an optimal answer.
            }
        }

        return lcs.reverse().toString(); // Reverse the collected characters to restore their original order.
    }

    public static void main(String[] args) { // Program execution starts here.
        Scanner sc = new Scanner(System.in); // Create a Scanner to read input.

        System.out.print("Enter first string: "); // Ask for the first string.
        String text1 = sc.nextLine(); // Read the first string.

        System.out.print("Enter second string: "); // Ask for the second string.
        String text2 = sc.nextLine(); // Read the second string.

        String lcs = findLCS(text1, text2); // Calculate one longest common subsequence.
        System.out.println("Longest Common Subsequence: " + lcs); // Print the actual subsequence.
        System.out.println("Length of LCS: " + lcs.length()); // Print the length of the subsequence.

        sc.close(); // Close the Scanner after reading the input.
    }
}

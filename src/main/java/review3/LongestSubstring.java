/*5. Problem Statement
Write a Java program to find the longest substring without repeating characters from a
given string.
Requirements:
        1. Traverse the string from left to right.
2. Maintain a substring containing only unique characters.
3. If a repeating character is found:
        ○ Move the starting index after the previous occurrence of that character.
4. Track and print the longest substring containing non-repeating characters.
Input
        LongestSubstringFindOut
Expected Output
LongestSub
        Explanation
● The substring "LongestSub" contains all unique characters.
        ● The next character repeats an already existing character, so the substring breaks.
● Hence, "LongestSub" is the longest substring without repeating characters.
        Constraint
● Use HashMap to store visited characters and their indexes.
● Solve the problem efficiently using the Sliding Window technique.*/


package main.java.review3;

import java.util.*;

public class LongestSubstring {
    public static void main(String[] args) {
        String s = "LongestSubstringFindOut";
        int n = s.length();
        int maxLength = 0;
        String longestSubstring = "";
        int left = 0;
        HashMap<Character, Integer> map = new HashMap<>();

        for (int right = 0; right < n; right++) {
            char currentChar = s.charAt(right);

            if (map.containsKey(currentChar) && map.get(currentChar) >= left) {
                left = map.get(currentChar) + 1;
            }

            map.put(currentChar, right);
            int currentLength = right - left + 1;

            if (currentLength > maxLength) {
                maxLength = currentLength;
                longestSubstring = s.substring(left, right + 1);
            }
        }

        System.out.println(longestSubstring);
    }
}

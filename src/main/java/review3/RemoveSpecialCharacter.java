/*4. Problem Statement
Write a Java program to remove all special characters from a string using Regular Expressions.
        Requirements:
        1. Accept a string containing alphabets, numbers, and special characters.
2. Remove all special symbols.
        3. Print the cleaned string.
Input
Java@123#Programming!
Expected Output
Java123Programming
        Constraint*/

package main.java.review3;

public class RemoveSpecialCharacter {

    public static void main(String[] args) {

        String str = "Java@123#Programming!";
        String cleanedStr = str.replaceAll("[^a-zA-Z0-9]", "");
        System.out.println(cleanedStr);
    }
}

/*Problem Statement
Write a Java program to find all pairs of elements in an array whose sum is equal to a given
number.
        Requirements:
        1. Create an integer array with multiple elements.
2. Take a target sum value.

3. Compare every possible pair of elements in the array.
4. Print all pairs whose addition equals the given sum.
        Example
        Input
Array: [1, 5, 7, -1, 5]
Target Sum: 12
Expected Output
        (5, 7)
(7, 5)
Explanation
● 5 + 7 = 12
        ● Another 5 exists in the array, so (7, 5) is also a valid pair.
        Constraint
● Use nested loops to check all possible pairs.
        ● Do not use advanced collections or hashing techniques.*/

package main.java.review3;

public class PairsOfElement {

    public static void main(String[] args) {

        int[] arr = {1, 5, 7, -1, 5};
        int targetSum = 12;

        for(int i=0; i<arr.length; i++){
            for(int j=i+1; j<arr.length; j++){
                if(arr[i] + arr[j] == targetSum){
                    System.out.println(" " + arr[i] + ", " + arr[j] + " ");
                }
            }
        }
    }
}

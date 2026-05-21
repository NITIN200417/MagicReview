/*2. Problem Statement
Write a Java program to remove duplicate elements from an ArrayList using Java 8
Streams.
        Requirements:
        1. Create an ArrayList containing duplicate integer values.
2. Use the Stream.distinct() method to remove duplicate elements.
        3. Store the unique elements in a new list.
4. Display:
        ○ Original ArrayList with duplicates
○ New ArrayList after removing duplicates

        Example
Input
[1, 10, 1, 2, 2, 3, 10, 3, 3, 4, 5, 5]

Output
ArrayList with duplicates: [1, 10, 1, 2, 2, 3, 10, 3, 3, 4, 5, 5]
ArrayList with duplicates removed: [1, 10, 2, 3, 4, 5]

Constraint
● Use only Java 8 Stream API (distinct() method) to remove duplicates.
● Preserve the insertion order of elements.*/

package main.java.review3;

import java.util.List;
import java.util.*;

public class removeDuplicate {

    static void main(String[] args) {

        List list = new ArrayList(List.of(1, 10, 1, 2, 2, 3, 10, 3, 3, 4, 5, 5));

        for(Object i : list){
            System.out.print(i + " ");
        }
        System.out.println();

        for(int i=0; i<list.size(); i++){
            for(int j=i+1; j<list.size(); j++){
                if(list.get(i) == list.get(j)){
                    list.remove(j);
                    j--;
                }
            }
        }
        for(Object i : list){
            System.out.print(i + " ");
        }
    }
}

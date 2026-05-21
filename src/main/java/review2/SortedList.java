package main.java.review2;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;

public class SortedList {

    public static void main(String[] args) {

        HashSet<Integer> hashSet = new HashSet<>();
        hashSet.add(5);
        hashSet.add(3);
        hashSet.add(9);
        hashSet.add(1);

        List<Integer> list = new ArrayList<>(hashSet);
        Collections.sort(list);

        System.out.println(list);
    }
}

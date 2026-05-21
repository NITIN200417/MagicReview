package main.java.review2;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ZeroToTheEnd {

    static void main(String[] args) {

        //int arr[] = {12, 0, 42, 0, 4};

        List<Integer> list = new ArrayList<>();
        list.add(12);
        list.add(0);
        list.add(42);
        list.add(0);
        list.add(4);

        for(int i=0; i<list.size(); i++){
            for(int j=i+1; j<list.size(); j++){
                if(list.get(i) == 0 && list.get(j) != 0){
                    Collections.swap(list, i, j);
                    break;
                }
            }

        }
        System.out.println(list);


    }
}

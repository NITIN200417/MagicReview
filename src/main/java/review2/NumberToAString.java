package main.java.review2;

import java.util.Scanner;

public class NumberToAString {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        String res = "";

        if(n % 3 == 0) res += "Pling";
        if(n % 5 == 0) res += "Plang";
        if(n % 7 == 0) res += "Plong";

        if(res.isEmpty()){
            res = String.valueOf(n);
        }

        System.out.println(res);
    }
}

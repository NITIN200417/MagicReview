package main.java.review2;

public class ReverseTheWords {

    static void main(String[] args) {

        String s = "Display the pattern like pyramid using the alphabet";

        String word[] = s.split(" ");

        int l = 0, r = word.length-1;

        while (l < r) {
            String temp = word[l];
            word[l] = word[r];
            word[r] = temp;
            l++;
            r--;
        }

        String res = String.join(" ", word);

        System.out.println(res);
    }
}

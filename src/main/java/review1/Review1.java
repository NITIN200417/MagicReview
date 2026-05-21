package main.java.review1;

import java.util.Scanner;

public class Review1 {

    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);
        int Visitor = sc.nextInt();

        for(int i=0; i<Visitor; i++){
            if(!sc.hasNextInt()){
                sc.next();
                continue;
            }
        }
        int number = sc.nextInt();

        if(number % 3 == 0 && number % 5 == 0){
            System.out.println("WIN GIFT");
        }

    }

}

package main.java.review2;

public class Patterns {

    public static void main(String[] args) {

        /*
         *
         **
         ***
         ****
         *****
         */

        for(int i=1; i<=5; i++){
            for(int j=1; j<=i; j++){
                System.out.print("*");
            }
            System.out.println();
        }

        System.out.println(" ------------------ ");

        /*
         *****
         ****
         ***
         **
         *
         */

        for(int i=5; i>=1; i--){
            for(int j=1; j<=i; j++){
                System.out.print("*");
            }
            System.out.println();
        }

        System.out.println(" ------------------ ");

        /*
        1
        22
        333
        4444
        55555
         */

        for(int i=1; i<=5; i++){
            for(int j=1; j<=i; j++){
                System.out.print(i);
            }
            System.out.println();
        }

        System.out.println(" ------------------ ");

        /*
        5
        44
        333
        2222
        11111
         */

        for(int i=5; i>=1; i--){
            for(int j=5; j>=i; j--){
                System.out.print(i);
            }
            System.out.println();
        }

        System.out.println(" ------------------ ");

        /*
        1
        12
        123
        1234
        12345
         */

        for(int i=1; i<=5; i++){
            for(int j=1; j<=i; j++){
                System.out.print(j);
            }
            System.out.println();
        }

        System.out.println(" ------------------ ");

        /*
        12345
        1234
        123
        12
        1
         */

        for(int i=5; i>=1; i--){
            for(int j=1; j<=i; j++){
                System.out.print(j);
            }
            System.out.println();
        }

        System.out.println(" ------------------ ");

        /*
        A
        BB
        CCC
        DDDD
        EEEEE
         */

        for(int i=1; i<=5; i++){
            char ch = (char)('A' + i- 1);
            for(int j=1; j<=i; j++){
                System.out.print(ch);
            }
            System.out.println();
        }

        System.out.println(" ------------------ ");

        /*
        1
        23
        456
        78910
         */

        int num=1;
        for(int i=1; i<=4; i++){
            for(int j=1; j<=i; j++){
                System.out.print(num);
                num++;
            }
            System.out.println();
        }

        System.out.println(" ------------------ ");

        /*
             *
            **
           ***
          ****
         *****
         */

        for(int i=1; i<=5; i++){
            for(int j=1; j<=5-i; j++){
                System.out.print(" ");
            }
            for(int j=1; j<=i; j++){
                System.out.print("*");
            }
            System.out.println();
        }

        System.out.println(" ------------------ ");

        /*
            *
           ***
          *****
         *******
        *********
         */

        for(int i=1; i<5; i++){
            for(int j=1; j<=5-i; j++){
                System.out.print(" ");
            }
            for(int j=1; j<=2*i-1; j++){
                System.out.print("*");
            }
            System.out.println();
        }

        System.out.println(" ------------------ ");

        /*
         *********
          *******
           *****
            ***
             *
         */

        for(int i=5; i>=1; i--){
            for(int j=1; j<=5-i; j++){
                System.out.print(" ");
            }
            for(int j=1; j<=2*i-1; j++){
                System.out.print("*");
            }
            System.out.println();
        }

        System.out.println(" ------------------ ");

        /*
          *
         ***
        *****
         ***
          *
         */

        for(int i=1; i<5; i++){
            for(int j=1; j<5-i; j++){
                System.out.print(" ");
            }
            for(int j=1; j<=2*i-1; j++){
                System.out.print("*");
            }
            System.out.println();
        }
        for(int i=3; i>=1; i--){
            for(int j=1; j<5-i; j++){
                System.out.print(" ");
            }
            for(int j=1; j<=2*i-1; j++){
                System.out.print("*");
            }
            System.out.println();
        }

        System.out.println(" ------------------ ");

        /*
            1
           121
          12321
         1234321
         */

        for(int i=1; i<=5; i++){
            for(int j=1; j<=5-i; j++){
                System.out.print(" ");
            }
            for(int j=1; j<=i; j++){
                System.out.print(j);
            }
            for(int j=i-1; j>=1; j--){
                System.out.print(j);
            }
            System.out.println();
        }

        System.out.println(" ------------------ ");

        /*
        1
        2 3
        4 5 6
        7 8 9 10
         */

        int n =1;
        for(int i=1; i<=4; i++){
            for(int j=1; j<=i; j++){
                System.out.print(n + " ");
                n++;
            }
            System.out.println();
        }

        System.out.println(" ------------------ ");

        /*

        1
        0 1
        1 0 1
        0 1 0 1
         */

        for(int i=1; i<=4; i++){
            for(int j=1; j<=i; j++){

                if((i+j)%2 == 0){
                    System.out.print("1 ");
                }
                else{
                    System.out.print("0 ");
                }
            }
            System.out.println();
        }

        System.out.println(" ------------------ ");

        /*
        1
        2 1
        3 2 1
        4 3 2 1
         */

        for(int i=1; i<=5; i++){
            for(int j=i; j>=1; j--){
                System.out.print(j + " ");
            }
            System.out.println();
        }

        System.out.println(" ------------------ ");

        /*
        1
        1 2
        1 2 3
        1 2 3 4
         */

        for(int i=1; i<=4; i++){
            for(int j=1; j<=i; j++){
                System.out.print(j + " ");
            }
            System.out.println();
        }

        System.out.println(" ------------------ ");

        /*
        4 3 2 1
        4 3 2
        4 3
        4
         */

        for(int i=4; i>=1; i--){
            for(int j=4; j>=4-i+1; j--){
                System.out.print(j+ " ");
            }
            System.out.println();
        }
    }
}

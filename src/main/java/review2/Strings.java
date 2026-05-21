package main.java.review2;

public class Strings {

    public static void main(String[] args) {

       /* String s1 = new String("remote");
        String s2 = new String(" car");

        System.out.println('r' + 0);
        System.out.println(' ' + 0);

        int s3 = s1.compareTo(s2);
        System.out.println(s3); */

      /*  String s1 = "Nitin";
        String s2 = "nitin";

        System.out.println(s1 == s2);
*/

//        System.out.println('' + 0);

        int num = 2325;
        int count=0;
        for(int i = 2325; i <= 2361; i++){
            char ch = (char) i;
            count++;
            System.out.print(ch + " ");
        }
        System.out.println(count);

        for(int i=2300; i<=2360; i++){
            char ch = (char) i;

            System.out.print(ch + " ");
        }

//        System.out.println((char)2525+(char) 2306);

        String s = "क" + "ऀ";
        System.out.println(s);


        //reverse string
        /*String s= "java";
        String rev = "";

        for(int i=s.length()-1; i>=0; i--){
            rev += s.charAt(i);
        }

        System.out.println(rev);*/


        //palindrome
        /*String s = "nitin";
//        String rev = new StringBuffer(s).reverse().toString();
        String rev = "";

        for(int i=s.length()-1; i>=0; i--){
            rev += s.charAt(i);
        }

        System.out.println(s.equals(rev));*/


        //count vowels in string
//        String s = "education";
//        int cnt = 0;
//
//        for(char ch : s.toCharArray()){
//            if("aeiou".indexOf(ch) != 1){
//                cnt++;
//            }
//        }
//        System.out.println(cnt);

        //remove duplicate
       /* String s = "programming";
        String res = "";

        for(int i=0; i<=s.length()-1; i++){
            if(res.indexOf(s.charAt(i)) == -1){
                res += s.charAt(i);
            }
        }
        System.out.println(res);
    }*/}
}

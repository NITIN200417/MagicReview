/*Problem Statement
Write a Java program to validate password strength using Regular Expressions.
        Requirements:
        1. Password must contain:
        ○ At least one uppercase letter
○ At least one lowercase letter
○ At least one digit

○ At least one special character
○ Minimum 8 characters
2. Print valid or invalid password.
        Input
Java@123
Expected Output
Strong Password
Constraint
● Use a single Regex expression for validation.*/


package main.java.review3;

public class Password {
    static void main(String[] args) {
        String password = "Java@123";
        String regex = "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[@$!%*?&])[A-Za-z\\d@$!%*?&]{8,}$";

        if (password.matches(regex)) {
            System.out.println("Strong Password");
        } else {
            System.out.println("Invalid Password");
        }
    }
}

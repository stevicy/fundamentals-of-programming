//working with if-else statement in Java

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        
        int num1 = 5, num2 = 15;
        System.out.println("First Number: " + num1);
        System.out.println("Second Number: " + num2);
        
        System.out.println();
        //1. evaluating if two numbers are equal
        if (num1==num2) {
            System.out.println(num1 + " == " + num2);
        }
        else {
            System.out.println(num1 + " and " + num2 + " are not equal.");
        }
        
        //2. evaluating other relational operators
        if (num1>num2) {
            System.out.println(num1 + " is greater than " + num2);
        }
        else if (num1>=num2) {
            System.out.println(num1 + " is greater than or equal to " + num2);
        }
        else if (num1<num2) {
            System.out.println(num1 + " is less than " + num2);
        }
        else {
            System.out.println("Invalid data.");
        }
        
        System.out.println();
        //3. working with string data and string method for if-else
        String set_uname = "steven";
        String set_pword = "payapaya0515";
        String username, password;
        Scanner io = new Scanner(System.in);
        
        System.out.print("Enter username: ");
        username = io.nextLine();
        System.out.print("Enter password: ");
        password = io.nextLine();
        
        System.out.println();
        if (set_uname.contentEquals(username) && set_pword.contentEquals(password)) {
            System.out.println("WELCOME!!!");
            System.out.println("Username:" + username);
            System.out.println("Password:" + password);
        }
        else {
            System.out.println("Username and or Password mismatch!!!");
        }
        
        System.out.println();
        
        io.close();
        
        //4. implementing ternary operator
        String text = "God will provide.";
        System.out.println("Original Text:" + text);
        
        String new_text = text.charAt(6) + "ove God.";
        System.out.println("New Text:" + new_text);
        
        String result = (new_text.contains("God")) ? "has an God!!" : "has no letter God!!";
        System.out.println();
        System.out.println("The new text " + result);
        
    }
}
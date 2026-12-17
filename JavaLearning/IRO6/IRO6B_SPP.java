import java.util.Scanner;

public class Main {
    
    public static void main(String[]args) {
        
        //Creating Scanner io Object name for input
        Scanner io = new Scanner(System.in);
        
        //Getting user input
        System.out.print("Enter your name: ");
        String name = io.nextLine();
        
        System.out.print("Enter your quote: ");
        String quote = io.nextLine();
        
        System.out.print("Enter your hobby: ");
        String hobby = io.nextLine();
        
        System.out.print("Enter your Bible verse: ");
        String bibleVerse = io.nextLine();
        
        //Applying the 7 distinct string methods:
        
        // 1. replace() - Replacing a specified character
        System.out.println("1. NAME: " + name);
        System.out.println("Original Text: "  + name);
        System.out.println("Replaced Text: " + name.replace('n', 'e'));
        System.out.println("");
        
        // 2. equals() - Checking two strings whether they are exactly equal or not  
        System.out.println("2. Checking if equal or not: " + hobby);
        String hobby_2 = "GYM";
        String hobby_3 = "GYM RAT";
        System.out.println(hobby + "==" + hobby_2 + "?" + hobby.equals(hobby_2)); // true
        System.out.println(hobby + "==" + hobby_3 + "?" + hobby.equals(hobby_3)); // false
        System.out.println("");
        
        // 3. replaceAll() - Replacing all the string with a new string
        String quote_1 = "2 Thessalonians 3:3";
        System.out.println("3. Replacing all the string with a new string: ");
        System.out.println("Original Text: " + quote);
        System.out.println("Replaced Text: " + quote.replaceAll(quote, quote_1));
        System.out.println("Quote: " + quote);
        System.out.println("Quote_1: " + quote_1);
        System.out.println("");
        
         // 4. endsWith() - checking wether string ends with specified character
        System.out.println("4. Checking wether string ends with specified character: " + hobby);
        System.out.println("GYM ends with M [T/F]?" + hobby.endsWith("M")); //true
        System.out.println("GYM ends with GY [T/F]?" + hobby.endsWith("GY")); //false
        System.out.println("");
         
        // 5. contentEquals() - checking string if it contains exact character sequence
        System.out.println("5. Checking string if it contains exact character sequence: " + quote);
        System.out.println("christ be your strength! is in " + quote + "?" + quote.contentEquals("christ be your strength!")); //true 
        System.out.println("strength is in " + quote + "T/F? " + quote.contentEquals("strength")); //false
        System.out.println("ist is in " + quote + "T/F? " + quote.contentEquals("ist")); //false
        System.out.println("");
        
        // 6. contains() - checking wether a string contains a character sequence
        System.out.println("6. Checking wether a string contains a character sequence: " + bibleVerse);
        System.out.println("is Proverbs in " + bibleVerse + "T/F? " + bibleVerse.contains("Proverbs")); //true
        System.out.println("is verbs in " + bibleVerse + "T/F? " + bibleVerse.contains("verbs")); //true
        System.out.println("is commit in " + bibleVerse + "T/F? " + bibleVerse.contains("commit")); //false
        System.out.println("");
        
        // 7. indexOf() - identifying the index of string's 1st occurence
        System.out.println("7. Identifying the index of string's 1st occurence: " + name);
        System.out.println("ven is at index " + name.indexOf("ven"));
        
        io.close();
    }
}
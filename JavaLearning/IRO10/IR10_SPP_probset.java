import java.util.Scanner;

public class Main {

    // Method to display the header
    static void displayHeader(String name) {
        System.out.println("Full Name: " + name + "\n");
    }

    // Method to get valid input
    static int getValidInput(int maxLength) {
        Scanner io = new Scanner(System.in);  // Changed from sc to io
        int n;
        while (true) {
            System.out.print("Enter how many letters to process (1 to " + maxLength + "): ");
            n = io.nextInt();
            if (n >= 1 && n <= maxLength) {
                break;
            } else {
                System.out.println("Invalid input. Try again.\n");
            }
        }
        return n;
    }

    // Method to show the verse based on a letter
    static void showVerse(char letter) {
        switch (letter) {
            case 'S':
                System.out.println("Bible Verse: 1 Samuel 16:7");
                System.out.println("Text: The LORD does not look at the things people look at.\nPeople look at the outward appearance, but the LORD looks at the heart.");
                break;
            case 'T':
                System.out.println("Bible Verse: Titus 2:11-12");
                System.out.println("Text: For the grace of God has appeared that offers salvation to all people.\nIt teaches us to say 'NO' to ungodliness and worldly passions...");
                break;
            case 'E':
                System.out.println("Bible Verse: Ephesians 2:8");
                System.out.println("Text: For it is by grace you have been saved, through faith—and this is not from yourselves,\nit is the gift of God.");
                break;
            case 'P':
                System.out.println("Bible Verse: Proverbs 16:3");
                System.out.println("Text: Commit to the LORD whatever you do, and he will establish your plans.");
                break;
            case 'e':
                System.out.println("Bible Verse: Exodus 14:14");
                System.out.println("Text: The Lord will fight for you; you need only to be still.");
                break;
            case 'N':
                System.out.println("Bible Verse: Nahum 1:7");
                System.out.println("Text: The Lord is good, a refuge in times of trouble. He cares for those who trust in Him.");
                break;
            default:
                System.out.println("No verse assigned for this letter.");
        }
    }

    // Main method
    public static void main(String[] args) {
        String fullName = "Steven Payapaya";
        displayHeader(fullName);

        // Remove spaces
        String nameOnly = fullName.replace(" ", "");
        int length = nameOnly.length();

        int n = getValidInput(length);

        System.out.println("\n--- Holy Verses for Letters ---");
        for (int i = 0; i < n; i++) {
            char letter = nameOnly.charAt(i);
            System.out.println("\nLetter: " + letter);
            showVerse(letter);
        }
    }
}
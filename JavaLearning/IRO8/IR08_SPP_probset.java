import java.util.Scanner;

public class Main {
    public static void main(String[]args) {
        
        String fullName = "Steven Payapaya";
        System.out.println("full_name: " + fullName);
        System.out.println();
        
        Scanner io = new Scanner(System.in);
        System.out.print("Enter a Letter: ");
        String letter = io.nextLine();
        
        switch (letter) {
            case "S" :
                System.out.println("Bible Verse: 1 Samuel 16:7");
                System.out.println("Text: The LORD does not look at the things people look at.\n People look at the outward appearance but the LORD looks at the heart.");
                break;
            case "T" : 
                System.out.println("Bible Verse: Titus 2:11-12");
                System.out.println("Text: For the grace of God has appeared that offers salvation to all people.\n It teaches us to say 'NO' to ungodliness and worldly passions...");
                break;
            case "E" :
                System.out.println("Bible Verse: Ephisians 2:8");
                System.out.println("Text: For it is by grace you have been save, throught fatih-and this is not from yourselves,\n it is the gift of God.");
                break;
            case "P" :
                System.out.println("Bible Verse: Proverbs 16:3");
                System.out.println("Text: Commit to the LORD whatever you do, and he will establish your plans.");
                break;
            case "e" : 
                System.out.println("Bible Verse: Exodus 14:14");
                System.out.println("Text: The Lord will fight for you; you need only to be still.");
                break;
            case "N" : 
                System.out.println("Bible Verse: Nahum 1:7");
                System.out.println("Text: The Lord is good, a refuge in times  of trouble. He cares for those who trust in Him.");
                break;
            default:
                System.out.println("No match letter.");
        }    
                
            io.close();
                
        
        
    }
}
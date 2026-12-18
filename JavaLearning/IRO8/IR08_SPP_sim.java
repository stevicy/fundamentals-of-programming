import java.util.Scanner;
import java.util.Random;

public class Main {
	public static void main(String[] args) {
		
		int set1, set2, set3, set4, n1, n2;
		Scanner io = new Scanner(System.in);
		Random randnum = new Random();
		
		System.out.println();
		System.out.print("Enter a Number [1-7]: ");
		n1 = io.nextInt();
		System.out.println("Inputted Number = " + n1);
		System.out.println();
		
		switch (n1) {
		    case 1: 
		        System.out.println("ONE");
		        break;
		    case 2:
		        System.out.println("TWO");
		        break;
		    case 3:
		        System.out.println("THREE");
		        break;
		    case 4: 
		        System.out.println("FOUR");
		        break;
		    case 5: 
		        System.out.println("FIVE");
		        break;
		    case 6: 
		        System.out.println("SIX");
		        break;
		    case 7:
		        System.out.println("SEVEN");
		        break;
		    default:
                System.out.println("Invalid Input!!!");
                break;
        }
		
         System.out.println();
         System.out.print("Enter a number [0-12]: ");
         n2 = io.nextInt();
         System.out.println("Input Number = " + n2);
         System.out.println();
         
         set1 = randnum.nextInt(0,5);   //generate random integer from 0-4
         set2 = randnum.nextInt(5,8);   //generate random integer from 5-7
         set3 = randnum.nextInt(8,10);    //generate random integer from 8-9
		 set4 = randnum.nextInt(10,13);   //generate random integer from 10-12
		 
		 System.out.println("\nSET1 = " + set1 + "\nSET2 = " + set2 + "\nSET3 = " + set3 + "\nSET4 = " + set4);
		 
		 System.out.println();
		 
		         if ((set1==n2) || (set2==n2) || (set3==n2) || (set4==n2)) {
		             switch (n2) {
		                 case 0: case 1: case 2: case 3: case 4: 
		                     System.out.println("Num is " + n2 + " is within SET1 value of " + set1); break;
		                 case 5:   
		                     System.out.println("Num is " + n2 + " is within SET1 and SET2 values of " + set1 + " " + set2); break;
		                 case 6: case 7: 
		                     System.out.println("Num is " + n2 + " is within SET2 value of " + set2); break;
		                 case 8: case 9: 
		                     System.out.println("Num is " + n2 + " is within SET3 value of " + set3); break;
		                 case 10: case 11: case 12: 
		                     System.out.println("Num is " + n2 + " is within SET4 value of " + set4); break;
		                 default: 
		                     System.out.println("Invalid input!"); break;
		             }
		}
        else {
            System.out.println("The inputted number doesn't match from any generated random integer value.");
        }
            
            
        System.out.println();
        io.nextLine();
        
        String text;
        int countText;
        
        System.out.print("Enter Text: ");  // i will be inputing a text called "Go"
        text = io.nextLine();
        
        countText = text.length();
        System.out.println("There are " + countText + " letters in the text.");
        switch (countText) {
            case 1 : 
                System.out.println( countText + " goal: keep going. ");
                break;
            case 2 :
                System.out.println( countText + " things I hold on to: Faith and Purpose. ");
                break;
            case 3 :
                System.out.println( countText + " step is all it takes to start. ");
                break;
            default :
                System.out.println( countText + " letters, and each one feels deep. ");
                break;
        
        } 
        
        System.out.println("Stay Humble and Keep moving forward even you don't understand. Everything Happens For a Reason.");
                
        
        io.close();

	}
}
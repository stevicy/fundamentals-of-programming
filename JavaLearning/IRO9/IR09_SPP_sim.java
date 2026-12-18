import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner io = new Scanner(System.in);

        // Basic while loop - count up to user input
        System.out.print("Enter a number: ");
        int end = io.nextInt();
        int count = 0;

        while (count <= end) {
            System.out.println("Counting: " + count);
            count++;
        }

        System.out.println("Done counting up to " + end + "\n");

        // While loop with break
        System.out.print("Start from: ");
        int start = io.nextInt();
        System.out.print("Count until: ");
        int limit = io.nextInt();
        System.out.print("Stop at: ");
        int stopAt = io.nextInt();

        if (start < limit && stopAt > start && stopAt <= limit) {
            while (true) {
                System.out.println("Number: " + start);
                if (start == stopAt) {
                    break;
                }
                start++;
            }
        } else {
            System.out.println("Invalid input for break loop.\n");
        }

        // While loop for student enrollment
        String answer = "yes";
        io.nextLine(); // clear buffer

        while (answer.equalsIgnoreCase("yes")) {
            System.out.print("Enter Student Name: ");
            String student = io.nextLine();
            System.out.print("Enter Course (BSIT/BSCS): ");
            String course = io.nextLine();

            System.out.println(student + " is enrolled in " + course + "\n");

            System.out.print("Add another? (yes/no): ");
            answer = io.nextLine();
        }

        // Do-while loop example
        int num = 0;
        do {
            System.out.println("Do-While Count: " + num);
            num++;
        } while (num < 5);

        // Do-while loop for sum
        int i = 0, sum = 0;
        do {
            sum += i;
            i++;
        } while (i <= 5);
        System.out.println("Final sum is: " + sum);

        io.close();
    }
}
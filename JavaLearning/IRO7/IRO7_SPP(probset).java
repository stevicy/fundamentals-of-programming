import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner io = new Scanner(System.in);

        // Personalized choices
        String[] choices = {
            "Cardo (Rock)", 
            "Tanggol (Paper)", 
            "Edward Scissorhand (Scissors)", 
            "Godzilla (Lizard)", 
            "Human (Spock)"
        };

        System.out.println("Options: 1-Cardo(Rock), 2-Tanggol(Paper), 3-Edward Scissorhand(Scissors), 4-Godzilla(Lizard), 5-Human(Spock)");
        
        System.out.print("Player 1, choose a number (1-5): ");
        int player1 = io.nextInt();

        System.out.println("Player 2, choose a number (1-5): ");
        int player2 = io.nextInt();

        // Winning conditions
        if (player1 == player2) { //here are function if player 1 and 2 are the same choices its a tie!. that's why System.out.println ("It's a tie!")
            System.out.println("It's a tie!");
        } else if ((player1 == 3 && player2 == 2) || (player1 == 2 && player2 == 1) || (player1 == 1 && player2 == 4) ||
                   (player1 == 4 && player2 == 5) || (player1 == 5 && player2 == 3) || (player1 == 3 && player2 == 4) ||
                   (player1 == 4 && player2 == 2) || (player1 == 2 && player2 == 5) || (player1 == 5 && player2 == 1) ||
                   (player1 == 1 && player2 == 3)) {
            System.out.println("Player 1 wins! " + choices[player1 - 1] + " beats " + choices[player2 - 1] + "!");
        } else {
            System.out.println("Player 2 wins! " + choices[player2 - 1] + " beats " + choices[player1 - 1] + "!");
        }

        io.close();
    }
}

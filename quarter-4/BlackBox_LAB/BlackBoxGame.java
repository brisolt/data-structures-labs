import java.util.Scanner;

public class BlackBoxGame
{
   public static void main(String[] args)
   {
      Scanner scanner = new Scanner(System.in);
      Board board = new Board();
      int guessesLeft = 20;
      int shotsLeft = 25;
   
      System.out.println("Welcome to the Black Box Game!");
   
      while (guessesLeft > 0 && shotsLeft > 0 && board.mirrorsLeft() > 0)
      {
         System.out.println();
         System.out.println("Shots left: " + shotsLeft +
                           " | Guesses left: " + guessesLeft +
                           " | Mirrors left: " + board.mirrorsLeft());
         board.display();
         System.out.print("Choose: S) Shoot, G) Guess, Q) Quit and Reveal All: ");
         String choice = scanner.nextLine().toUpperCase();
      
         if (choice.equals("S"))
         {
            System.out.print("Fire from station: ");
            char station = scanner.nextLine().charAt(0);
            String result = board.fireLaser(station);
            System.out.println("Laser exited at station: " + result);
            shotsLeft--;
         }
         else if (choice.equals("G"))
         {
            System.out.print("Enter guess row (1-10): ");
            int row = scanner.nextInt();
            System.out.print("Enter guess col (1-10): ");
            int col = scanner.nextInt();
            scanner.nextLine(); // consume newline
            if (board.guessMirror(row, col))
            {
               System.out.println("Correct! Mirror revealed.");
            }
            else
            {
               System.out.println("Incorrect.");
            }
            guessesLeft--;
         }
         else if (choice.equals("R"))
         {
            System.out.println("You gave up. Here's where the mirrors were:");
            board.revealAll();
            board.display();
            break;
         }
         else
         {
            System.out.println("Invalid input.");
         }
      }
   
      if (board.mirrorsLeft() == 0)
      {
         System.out.println("You found all mirrors. You win!");
      }
      else
      {
         System.out.println("Game over. Try again!");
      }
   
      scanner.close();
   }
}

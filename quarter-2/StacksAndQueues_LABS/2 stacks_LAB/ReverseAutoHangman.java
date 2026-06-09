import java.util.*;
public class ReverseAutoHangman
{

   private static Scanner input = new Scanner(System.in);
   private static String theme = "";
   private static String word = "";

   public static MyStack<String> make(String w)
   {
      MyStack<String> s = new MyStack<String>();
      for (int h = 0 ; h < w.length() ; h++)
         s.push("" + w.charAt(h));
      return s;
   }

   // public static String processGuess(String in)
//    {
//       while (true)
//       {
//          in = in.toLowerCase();
//          if (in.length() == 1) // one letter
//          {
//             char ch = in.charAt(0);
//             int ascii = (int) ch;
//             if ( (ascii >= 65 && ascii <= 90) || (ascii >= 97 && ascii <= 122) ) // checks if its a letter A-Z or a-z
//             {
//                return in;
//             }
//          }
//          return "Invalid text, try again.";
//       }
//    }
   
   public static void main(String args[])
   {
      int score = 0;
      System.out.println("Auto Reverse Hangman");
      System.out.print("\n Player 1, please input any word: ");
      word = input.nextLine();
      System.out.println("\n Player 1, please enter a theme for the word: ");
      theme = input.nextLine();
      System.out.println("\n\n\n\n\n\n\n\n\n\n\n\n\n");
      MyStack s = make(word);
      
      
      String guess = "";
      String done = "" + s.pop();
      int lol = s.size() - 1;
      
      int add = 0;
      
      while (true)
      {
         System.out.println("Theme: " + theme);
         System.out.println("Score: " + score);
         
         for (int h = 0 ; h < lol + 1 ; h++)
         {
            System.out.print("_ ");
         }  
         
         System.out.println(done + "\n");
         System.out.println("Enter guess, 1 letter.");
         guess = input.nextLine().toLowerCase();
         if (guess.toLowerCase().equals((s.peek() + "").toLowerCase()))
         {
            add = lol + 1;
            score += add;
            lol--; 
            s.pop();
            done = guess + " " + done;
            System.out.println();
         }
         else
         {
            add = word.length() - lol - 1;
            score -= add;
            lol--;
            done = s.pop() + " " + done;
            System.out.println();
         }
         
         if (s.isEmpty())
         {
            System.out.println(" ----- GAME OVER ----- ");
            System.out.println(done + "\n");
            break;
         }
         
         System.out.println("Nice guess, your score now is " + score + "\n");
         
      }

      System.out.println("The word you were looking for was " + word + ", you had a total of " + score + " points.");
      
   }
   
   

}
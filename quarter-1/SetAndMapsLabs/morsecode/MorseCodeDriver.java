// b soltani 2024.
import java.util.*;
import java.io.*;

public class MorseCodeDriver
{
   static Map<String, String> map = MorseCode.setupMap();

   public static void main(String[]arg)throws IOException
   {
   
      System.out.println(map);
   
      Scanner input = new Scanner(System.in);
      String ans = "";
      String finished = "";
      
      System.out.println("Encode (e) or Decode (d)?");
      ans = input.nextLine();
      if (ans.equals("encode") || ans.equals("e"))
      {
         System.out.println("--. .. ...- . / -- . / .- / ... . -. - . -. -.-. . / .- -. -.. / .. / .-- .. .-.. .-.. / -.-. --- -. ...- . .-. -. / .. - / \n- --- / -- --- .-. ... . / -.-. --- -.. . .-.-.-");
         System.out.println("Oh wait, you don't know morse code. You wouldn't be using this if you did.");
         System.out.println("Give me an English sentence and I will convert it into morse code.");
         
         ans = input.nextLine().toUpperCase();
         for (int h = 0 ; h < ans.length() ; h ++)
         {
            if (!(("" + ans.charAt(h)).equals(" ")))
               finished += map.get("" + ans.charAt(h)) + " ";
            else
               finished += " / ";
         }
         System.out.println(finished);
         return;
         
      }
      else if (ans.equals("decode") || ans.equals("d")) 
      {
         System.out.println("Give me a Morse code sentence, and I will convert it into English.");
         map = MorseCode.flip(map);
         ans = input.nextLine();
      
         String[] words = ans.split(" / "); 
         for (String word : words) 
         {
            String[] letters = word.split(" ");
            for (String letter : letters) 
            {
               finished += map.getOrDefault(letter, letter) + ""; //  geeks for geeks, i guess its kinda like a switch case where you have the if it fulfills the condition, in this case, if it is in the map, or if it doesnt, where it has the default case. pretty gnarly!!!
            }
            finished += " "; 
         }
         System.out.println(finished.trim()); 
      }         
      
      else
      {
         System.out.println("You dumbass.");
         return;
      }
      
   
   }
}
   

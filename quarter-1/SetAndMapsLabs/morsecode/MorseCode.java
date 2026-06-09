//    d oberle 2021.
import java.util.*;
import java.io.*;

public class MorseCode
{
   //here are two arrays, one of English characters and one of their corresponding Morse Code equivalents.
   //english[i] is the English equivalent of code[i] for every index i in the arrays.
   public static final String [] english = {"A","B","C","D","E","F","G","H","I","J","K","L","M","N","O","P","Q","R","S","T","U","V","W","X","Y","Z",
            					  "0","1","2","3","4","5","6","7","8","9",
            					  ".",",",":","?","'","-","_","(",""+(char)(34),"@","="};	//char 34 is the quote character
   public static final String [] code = {".-","-...","-.-.","-..",".","..-.","--.","....","..",".---","-.-",".-..","--","-.","---",".--.","--.-",".-.","...","-","..-","...-",".--","-..-","-.--","--..",
            				  "-----",".----","..---","...--","....-",".....","-....","--...","---..","----.",
            				  ".-.-.-","--..--","---...","..--..",".----.","-....-","-..-.","-.--.-",".-..-.",".--.-.","-...-"};
                          
                          
   public static Map<String, String> setupMap()
   {
      Map<String, String> map = new HashMap<String, String>();
      
      for (int skib = 0 ; skib < english.length ; skib++)
         map.put(english[skib], code[skib]);
      
      return map;
   }
   
   public static Map flip(Map<String, String> m)
   {
      Map<String, String> flippedMap = new HashMap<>();
      for (Map.Entry<String, String> entry : m.entrySet())
      {
         flippedMap.put(entry.getValue(), entry.getKey());
      }
      return flippedMap;

   }
   
      	

   	
}
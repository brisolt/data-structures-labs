import java.io.*;
import java.util.*;

public class FileManager
{
   public static void main(String[] args) throws IOException // my new favorite syntax: throws. so fun and easy makes my life ez
   {
      generateEmployeeFile("hashData.txt", 10000);
   }

   public static void generateEmployeeFile(String filename, int count) throws IOException 
   {
      PrintWriter writer = new PrintWriter(new FileWriter(filename));
      for (int h = 0; h < count; h++) 
      {
         String name = generateRandomName();
         writer.println(h + " " + name);
      }
      writer.close();
      System.out.println("File made with " + count + " employees.");
   }

   public static String generateRandomName() 
   {
      String vowels = "aeiou", consonants = "bcdfghjklmnpqrstvwxyz";
      Random rand = new Random();
   
      int length = 3 + rand.nextInt(6);
      StringBuilder name = new StringBuilder();
   
      for (int h = 0; h < length; h++) 
      {
         if (h % 2 == 0) 
         {
            name.append(consonants.charAt(rand.nextInt(consonants.length()))); // always a pain to use chars but substring are worse so...
         } 
         else 
         {
            name.append(vowels.charAt(rand.nextInt(vowels.length())));
         }
      }
   
      return name.toString();
   }
}

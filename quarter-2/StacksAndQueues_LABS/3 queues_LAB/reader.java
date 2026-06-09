/*
   Author: Brian Soltani
   Modified: 7 December 2024
   Description: App that reads "traffix.txt" and transcripts it to be used in the "TrafficSim.java" file.
*/

import java.io.*;
import java.util.*;

public class reader
{

   private static String filePath = "traffic.txt";

   public reader(String filePath)
   {
      this.filePath = filePath;
   }

   public static Map<Integer, String> transcribe() throws IOException
   {
      Map<Integer, String> data = new LinkedHashMap<>();
        try (Scanner scanner = new Scanner(new File(filePath))) 
        {
            int index = 1;
            while (scanner.hasNextLine()) 
            {
                String line = scanner.nextLine();
                String relevant = line.split("--")[0].trim();
                if (!relevant.isEmpty()) 
                    data.put(index, relevant);
                index++;
            }
        }
        return data;
   }
   
   public static Map<Integer, String> withComments() throws IOException
   {
      Map<Integer, String> data = new LinkedHashMap<>();
      try (Scanner scanner = new Scanner(new File(filePath)))
      {
         int index = 1;
         while (scanner.hasNextLine())
         {
            String line = scanner.nextLine();
            data.put(index, line);
            index++;
         }
      }
      return data;
   }
   
   public static void edit(int lineNumber, String newData) throws IOException
   {
      List<String> lines = new ArrayList<>();
      try (Scanner scanner = new Scanner(new File(filePath)))
      {
         int index = 1;
         while (scanner.hasNextLine())
         {
            String line = scanner.nextLine();
            if (index == lineNumber)
            {
               String comment = line.contains("--") ? " --" + line.split("--")[1] : "";
               lines.add(newData + comment);
            }
            else
               lines.add(line);
            index++;
         }
      }
      
      try (BufferedWriter writer = new BufferedWriter(new FileWriter(filePath)))
      {
         for (String upd : lines)
         {
            writer.write(upd);
            writer.newLine();
         }
      }
      
   }
   // TESTING READER CLASS
   // public static void main(String args[])
//    {
//       try
//       {
//       
//          reader tester = new reader("traffic.txt");
//          
//          Map<Integer, String> data = tester.transcribe();
//          System.out.println("Content:");
//          for (Integer key : data.keySet())
//          {
//             String val = data.get(key);
//             System.out.println(val);
//          }
//       
//       }
//       catch (IOException s)
//       {
//          s.printStackTrace();
//       }
//    }

}
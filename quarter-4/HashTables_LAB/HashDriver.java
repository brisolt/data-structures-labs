import java.io.*;
import java.util.*;

public class HashDriver
{
   private static final int TABLE_SIZE = 1000; // see i uploaded the 10,000,000 one and... wasnt pretty... but it still works i swear. heres my 10k one
   private static Tree[] hashTable = new Tree[TABLE_SIZE];

   public static void main(String[] args) throws IOException
   {
      File dataFile = new File("hashData.txt");
      if (!dataFile.exists()) {
         FileManager.generateEmployeeFile("hashData.txt", 10000);
      }
      loadEmployees("hashData.txt");

      Scanner input = new Scanner(System.in);
      System.out.print("Enter an employee name to search: ");
      String searchName = input.nextLine().trim().toLowerCase();

      Employee temp = new Employee(0, searchName);
      int index = Math.abs(temp.hashCode()) % hashTable.length;

      long start = System.currentTimeMillis();
      Employee found = (Employee) hashTable[index].findAndReturn(temp);
      long end = System.currentTimeMillis();

      if (found != null)
      {
         System.out.println("Employee number: " + found.getNum());
      }
      else
      {
         System.out.println("Employee not found.");
      }

      System.out.println("Search took " + ((end - start) / 1000.0) + " seconds.");
   }

   public static void loadEmployees(String filename) throws FileNotFoundException // :D
   {
      Scanner scanner = new Scanner(new File(filename));

      while (scanner.hasNextLine())
      {
         String[] parts = scanner.nextLine().split("\\s+", 2);
         int number = Integer.parseInt(parts[0]);
         String name = parts[1].trim().toLowerCase();

         Employee emp = new Employee(number, name);
         int index = Math.abs(emp.hashCode()) % hashTable.length;

         if (hashTable[index] == null)
         {
            hashTable[index] = new Tree();
         }

         hashTable[index].add(emp);
      }

      scanner.close();
   }
}

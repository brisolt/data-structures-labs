import java.util.*;
import java.io.*;

public class LinkedWeb
{
   
   static Map<String, WebNode<Country>> risk = new HashMap<String, WebNode<Country>>();
   
   public static void main(String args[]) // my crappy driver. ayy!
   {
   
      Scanner input = new Scanner(System.in);
      
      
   
      try {
         fileToMap(); //pop. map
         // printMap();
         
         String c1 = "";
         String c2 = "";
         
         while (true)
         {
            System.out.print("-----------------------------------------------\nCountry 1: ");
            c1 = input.nextLine();
            if (!risk.containsKey(c1))
               System.out.println("Country 1 is invalid. Try again.");
            else
               break;
               
         }

         while (true)
         {
            System.out.print("Country 2: ");
            c2 = input.nextLine();
            if (!risk.containsKey(c2))
               System.out.println("Country 2 is invalid. Try again.");
            else
               break;
         }
             
         System.out.println("");
         List<String> path = shortestPath(c1,c2);
         System.out.println(path);
         
         if (path.size() == 2)
         {
            System.out.println("theyre adjacent if you couldnt tell...");
         }
         else
         {
            System.out.println("\n" + c1 + " and " + c2 + " are/is " + (path.size() - 2) + " countries away.");
         }
         
      } catch (FileNotFoundException e) {
         System.out.println("RiskMap.txt file not found.");
      }
   }
      
   public static void printMap() // ignore, used to print out the HashMap and make sure my constructor and the methodcalls works
   {
      for (Map.Entry<String, WebNode<Country>> entry : risk.entrySet()) {
         String countryName = entry.getKey();
         WebNode<Country> node = entry.getValue();
         List<String> neighbors = node.getNeighborsList();
      
         System.out.println("Country: " + countryName);
         System.out.print("Neighbors: ");
         for (String neighbor : neighbors) {
            System.out.print(neighbor + " ");
         }
         System.out.println("\n");
      }
   }
   
   public static void fileToMap() throws FileNotFoundException
   {
      
      Scanner read = new Scanner(new File("RiskMap.txt"));
      
      
      while (read.hasNextLine())
      {
          
         String line = read.nextLine();
            
         if (!line.startsWith("//")) // skips continent name
         {
            String[] parts = line.split(" ");
            String cn = parts[0];
            ArrayList<String> neighbors = new ArrayList<String>();
            for (int h = 1 ; h < parts.length ; h++)
            {
               neighbors.add(parts[h]);
            }
               
            risk.put(cn, new WebNode(neighbors, new Country()));
         }
            
      }
         
      read.close();
      
   }

   public static List<String> shortestPath(String a, String b) 
   /*
      i implemented a breadth first search for traversal
      
      
      ok so funny story
      after you asked me what algorithm i used, i was like oh- i didn't use any resources on the slideshows and kinda just winged it...
      so i wanted to figure out HOW i did this.
      i seem to have... accidentally made something that already exists?
      i was like
      oh- we have our starting. lets consider its neighbors, too, and their neighbors, until we have everything
      its FIFO- so we should use a queue, and there could be 2+ neighbors per, and neighbors are in list format, so lets use a list of sorts.
      ... and we'll have to take out the nodes that we've visited so we dont end up in an infinite loop since the web goes both ways
      after that, we just keep going until we reached B.
      and after some trial and error... i recreated a bfs. wowza
      anywho, im the best. :DDD
   */
   {
      Queue<List<String>> pp = new LinkedList<>(); // bfs queue
      Set<String> done = new HashSet<>(); // visited nodes
      
      pp.offer(List.of(a));
      done.add(a);
      
      while (!pp.isEmpty())
      {
         List<String> curr = pp.poll();
         String temp = curr.get(curr.size() - 1); // current one
         
         if (temp.equals(b))
            return curr;
            
         for (String n : risk.get(temp).getNeighborsList()) // add neighbors
         {
            if (!done.contains(n)) // this should work for webs that are circular as well, i would think, cz of this
            {
               done.add(n);
               List<String> np = new ArrayList<>(curr);
               np.add(n);
               pp.offer(np); // ill never get over the crappy syntax of queues. push and pop 4 life.
            }
         }
         
      }
      
      return null;
      
   }
   
}
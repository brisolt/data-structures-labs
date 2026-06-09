/*
   Author: Brian Soltani
   Modified: 7 December 2024
   Description: An app that utilizes queues, maps, file reading, and the "Car" object to make a functioning intersection at a stoplight.
*/

import java.util.*;
import java.io.*;

public class TrafficSim
{

   private static MyQueue mainStreetQueue;
   private static MyQueue mapleAveQueue;
   
   private static int mainStreetGreenTime;
   private static int mapleAveGreenTime;
   private static int mainStreetCarProb;
   private static int mapleAveCarProb;
   private static int lightCycles;

   public static void readInput() throws IOException
   {
      Scanner input = new Scanner(System.in);
      Map<Integer, String> data = reader.withComments();
      System.out.println("===CURRENT DATA===\n");
      for (Integer key : data.keySet())
            System.out.println(data.get(key)); 
      System.out.print("Would you like to change the data (Y/N): ");
      String yn = "";
      yn = input.nextLine();
      if (yn.equals(("N").toLowerCase()))
      {
         data = reader.transcribe();
         mainStreetGreenTime = Integer.parseInt(data.get(1));
         mainStreetCarProb = Integer.parseInt(data.get(2));
         mapleAveGreenTime = Integer.parseInt(data.get(3));
         mapleAveCarProb = Integer.parseInt(data.get(4));
         lightCycles = Integer.parseInt(data.get(5));
         return;
      }
     
         System.out.println("\nWhat would you like the MAIN STREET GREEN LIGHT TIME to be?");
         mainStreetGreenTime = input.nextInt();
         reader.edit(1, "" + mainStreetGreenTime);
         
         System.out.println("\nWhat would you like the MAIN STREET CAR PROBABILITY to be (1-100)?");
         mainStreetCarProb = input.nextInt();
         reader.edit(2, "" + mainStreetCarProb);
         
         System.out.println("\nWhat would you like the MAPLE AVE. GREEN LIGHT TIME to be?");
         mapleAveGreenTime = input.nextInt();
         reader.edit(3, "" + mapleAveGreenTime);
         
         System.out.println("\nWhat would you like the MAPLE AVE. CAR PROBABILITY to be (1-100)?");
         mapleAveCarProb = input.nextInt();
         reader.edit(4, "" + mapleAveCarProb);
         
         System.out.println("\nHow many LIGHT CYCLES do you want to do?");
         lightCycles = input.nextInt();
         reader.edit(5, "" + lightCycles);
         
         data = data = reader.withComments();
         System.out.println("\n\n===UPDATED DATA===");
         for (Integer key : data.keySet())
            System.out.println(data.get(key));
      
   }
   
   public static void simLightCycle()
   {
      int numCars = 0;
      mapleAveQueue = new MyQueue<Car>();
      mainStreetQueue = new MyQueue<Car>();
      double name = Math.random() * 10000;
      for (int h = 1 ; h <= lightCycles ; h++)
      {
         System.out.println("\n=== LIGHT CYCLE " + h + " ===");
         System.out.println("\nMain St. GREEN\n");
         for (int j = 1 ; j <= mainStreetGreenTime ; j++)
         {
            
            System.out.println(">> Time Increment: " + j);
            
              
            if ((Math.random() * 100) < mainStreetCarProb)
            {
               name = Math.random() * 1000;
               mainStreetQueue.add(new Car((int) name));
            }
            if ((Math.random() * 100) < mapleAveCarProb) // cars still building up in Maple Street
            {
               name = Math.random() * 1000;
               mapleAveQueue.add(new Car((int) name));
            }
            if (!mainStreetQueue.isEmpty()) // Green light Main St. means cars will go (removed from Queue)
            {
               mainStreetQueue.remove();
               numCars++;
            }
            System.out.println("\n     " + visual(mainStreetQueue) + " (" + (mainStreetQueue.size()) + " cars)");
            System.out.println("     " + visual(mapleAveQueue) + " (" + (mapleAveQueue.size()) + " cars)\n");
            
          }
          
            System.out.println("\nMaple Ave. GREEN\n");
            for (int g = 1 ; g <= mapleAveGreenTime ; g++)
            {
               System.out.println(">> Time Increment: " + g);
               if ((Math.random() * 100) < mainStreetCarProb)
               {
                  name = Math.random() * 1000;
                  mainStreetQueue.add(new Car((int) name));
               }
               
               if ((Math.random() * 100) < mainStreetCarProb)
               {
                  name = Math.random() * 1000;
                  mapleAveQueue.add(new Car((int) name));
               }
               
               if (!mapleAveQueue.isEmpty()) // Green light Maple Ave. means cars can go (removed from Queue)
               {
                  mapleAveQueue.remove();
                  numCars++;
               }
               System.out.println("\nMain Street Visual:");
               System.out.println("     " + visual(mainStreetQueue) + " (" + (mainStreetQueue.size()) + " cars)");
               System.out.println("Maple Ave. Visual:");
               System.out.println("     " + visual(mapleAveQueue) + " (" + (mapleAveQueue.size()) + " cars)\n");

            }
            
          
         System.out.println("\n  > " + numCars + " cars have made it through the light so far.");
         
         }
      System.out.print("===================================");
      System.out.println("\n" + numCars + " cars made it through the light at the end of the simulation.");
   }

   public static String visual(MyQueue s)
   {
      String viz = "";
      for (int i = 0 ; i < s.size() ; i++)
      {
         viz += "*";
      }
      return viz;
   }

   public static void main(String args[])
   {
      try
      {
         readInput();
         simLightCycle();
      }
      catch (IOException s)
      {
         s.printStackTrace();
      }
   }
}
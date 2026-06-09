/*
   Author: Brian Soltani
   Modified: 7 December 2024
   Description: "Car" object used in the "TrafficSim.java" file.
*/

public class Car
{

// this seems useless. and the funny part is you were just telling us about
// overusing Object programming hahaha, i was expecting to do more with it so... oops

   private int id;
   
   public Car(int id)
   {
   
      this.id = id;
   
   }
   
   public int getID()
   {
      return id;
   }
   
   public String toString()
   {
      return "" + id;
   }
      
}
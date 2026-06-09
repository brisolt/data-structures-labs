/*
Good Ol' BS' super duper cool driver

its so cool that it lets the user pick stuff
this is NOT a communist government.
NOT i say.

*/

import java.util.Scanner;

public class driver
{

   public static double cero = 0.0001;
   public static double minimum = -50.0;
   public static double maximum = 50.0;
   public static double diff = maximum - minimum;
   public static double resolution = 100.0;

   public static void main(String arg[])
   {
      Scanner input = new Scanner(System.in);
   
      // coeffs
      System.out.print("Enter the degree of the polynomial: ");
      int degree = input.nextInt();
   
      double[] coefficients = new double[degree + 1];
   
      for (int i = 0; i <= degree; i++)
      {
         int currentPower = degree - i;
         System.out.print("Enter coefficient for the x^" + currentPower + " term: ");
         coefficients[i] = input.nextDouble();
      }
   
      // range
      System.out.print("Enter bottom-bound domain: ");
      double minimum = input.nextDouble();
   
      System.out.print("Enter top-bound domain: ");
      double maximum = input.nextDouble();
   
      System.out.print("Enter the number of x steps: ");
      double resolution = input.nextDouble();
   
      System.out.print("Enter precision (how close to zero is 'zero'): ");
      double cero = input.nextDouble();
   
      double diff = maximum - minimum;
      double step = diff / resolution;
   
      double[] xSet = new double[(int) resolution];
      double temp = 0;
      for (int h = 0; h < xSet.length; h++)
      {
         xSet[h] = minimum + temp;
         temp += step;
      }
   
      // print
      Equation ex = new Equation(coefficients);
      System.out.println("Approximate roots:");
      System.out.println(Equation.toString(ex.zeros(cero, xSet)));
   
      input.close();   }

}
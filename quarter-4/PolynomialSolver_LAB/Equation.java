/*

Brian Soltani's EPIC EPIC poly solver
(its epic btw)
its so epic that its just
simply so epic
dy/dx

*/


import java.util.*;
// import java.util.HashSet;
// import java.util.Set;

public class Equation
{

   private double[] coefficients;
   private int degree;

   public Equation(double[] coefficients)
   {
      this.coefficients = coefficients;
      degree = getDegree(coefficients);
   }

/*
   Wait this is so cool. Someone suggested to me to have a f(x) function and you better believe I absolutely fanboyed over this/
   Like- is it not so clean? f(2.5) in Java code. gjerijfiewhugewh
   :OOOO
*/
   public double f(double input)
   {
      double output = 0;
      for (int i = 0; i < coefficients.length; i++)
      {
         int power = degree - i;
         output += coefficients[i] * Math.pow(input, power);
      }
      return output;   
      }
   
/*
   Returns the degree of the polynomial provided the set of coefficients keeping track of any equations starting with 0
       e.g. 0x^4 + 2x^3 + 2 would return 3 as the fourth degree is being multiplied by zero.
       
   @param coefficients a list of the coefficients for the polynomial equation
       e.g. [ 4, 2, -1, 0, 5 ] referrs to 4x^4 + 2x^3 -x^2 + 0x + 5
       
   @return the int value of the degree
*/
   public int getDegree(double[] x)
   {
      for (int h = 0 ; h < x.length ; h++)
      {
         if (x[h] != 0)
         {
            return x.length - (h + 1);
         }
      }
      
      return 0;
   }
   
   public double[] zeros(double superDuperCloseToZeroLikeAlmostThere, double[] precisionFactor)
   {
      HashSet<Double> zeroSet = new HashSet<Double>(); // thank you whoever said we should use a set.
   
      int[] signChangeZones = rootRange(precisionFactor);
   
      for (int k = 0; k < signChangeZones.length; k++)
      {
         double lower = precisionFactor[signChangeZones[k]];
         double upper = precisionFactor[signChangeZones[k] + 1];
         double mid = (lower + upper) / 2.0;
      
         while (Math.abs(upper - lower) > superDuperCloseToZeroLikeAlmostThere)
         {
            if (!opposite(f(lower), f(mid)))
            {
               lower = mid;
            }
            else if (!opposite(f(mid), f(upper)))
            {
               upper = mid;
            }
            else
            {
               System.out.println("Bisection error");
            }
         
            mid = (lower + upper) / 2.0;
         }
      
         zeroSet.add(mid);
      }
   
      double[] zeroes = new double[zeroSet.size()];
      int m = 0;
   
      for (double zero : zeroSet)
      {
         zeroes[m] = zero;
         m++;
      }
   
      Arrays.sort(zeroes);
   
      return zeroes;   
   }
   
   
   
   private int[] rootRange(double[] precisionFactor)
   {
      
      HashSet<Integer> indexSet = new HashSet<Integer>();
   
      for (int i = 0; i < precisionFactor.length - 1; i++)
      {
         if (opposite(f(precisionFactor[i]), f(precisionFactor[i + 1])))
         {
            indexSet.add(i);
         }
      }
   
      int[] vals = new int[indexSet.size()];
      int i = 0;
   
      for (int index : indexSet)
      {
         vals[i] = index;
         i++;
      }
   
      Arrays.sort(vals);
   
      return vals;   
      
   }

   public static boolean opposite(double h, double g)
   {
      return h * g < 0;
   }

   public static String toString(double[] arr)
   {
   
      if (arr.length == 0)
         return "[ ]";
      if (arr.length == 1)
         return "[ " + arr[0] + " ]";
   
      String retVal = "[ ";
      for (int h = 0 ; h < arr.length - 1; h++)
      {
         retVal += arr[h] + ", ";
      }
      
      retVal += arr[arr.length - 1];
      retVal += " ]";
      return retVal;
      
   }

}
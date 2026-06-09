//d oberle - doberle@fcps.edu.
import java.awt.Color;

public class SandUtilities
{
  //pre : c!= null.
  //post: returns the inverted color from the one sent as c.
   public static Color invert(Color c)
   {
      return new Color(255 - c.getRed(), 255 - c.getGreen(), 255 - c.getBlue());
   }
   
   //pre:   m!= null
   //post:  for each non-null element of m, changes it to its inverted color
   //       skips any color c for which SandArtPanel.isPlatformColor(c) is true
   public static void invertColors(Color[][]m)
   {
      for (int h = 0 ; h < m.length ; h++)
      {
         for (int g = 0 ; g < m[0].length ; g++)
         {
            Color temp = m[h][g];
            if (temp == null || SandArtPanel.isPlatformColor(temp))
            {
               continue;
            }
            m[h][g] = invert(temp);
         }
      }
   }
   
   //pre:   m is a square 2-D array (m.length==m[0].length).
   //post:  flips the array upside down.
   public static void flipUpsideDown(Object[][]m)
   {
      int r = m.length;
      for (int h = 0 ; h < r/2 ; h++)
      {
         Object[] row = m[r - 1 - h];
         m[r - 1 - h] = m[h];
         m[h] = row;
      }
   }
   
   //pre:   m is a square 2-D array (m.length==m[0].length)
   //post:  rotates the array 90 degrees to the left
   public static void rotateLeft(Object[][] m) 
   {
      int rows = m.length;
      int cols = m[0].length;   
      Object[][] rotated = new Object[cols][rows];
   
      for (int i = 0; i < rows; i++)
      {
         for (int j = 0; j < cols; j++) 
         {
            rotated[cols - 1 - j][i] = m[i][j];
         }
      }
   
      for (int i = 0; i < rotated.length; i++) {
         for (int j = 0; j < rotated[0].length; j++) 
         {
            m[i][j] = rotated[i][j];
         }
      }
   
      for (int i = rotated.length; i < m.length; i++) 
      {
         m[i] = null; // remove extra rows
      }
   }

   //pre:   m is a square 2-D array (m.length==m[0].length)
   //post:  rotates the array 90 degrees to the right
   public static void rotateRight(Object[][] m)
   {
      int rows = m.length;
      int cols = m[0].length;
      Object[][] rotated = new Object[cols][rows];
   
      for (int h = 0 ; h < rows ; h++)
      {
         for (int g = 0 ; g < cols ; g++)
         {
            rotated[g][rows - 1 - h] = m[h][g];
         }
      }
   
      for (int h = 0 ; h < rotated.length ; h++)
      {
         if (h >= m.length || m[h] == null || m[h].length != rotated[h].length)
         {
            m[h] = new Object[rotated[h].length];
         }
      
         for (int g = 0 ; g < rotated[h].length ; g++)
         {
            m[h][g] = rotated[h][g];
         }
      }
   
      for (int h = rotated.length ; h < m.length ; h++)
      {
         m[h] = null;
      }   }     
   
   
   public static void main (String [] arg)
   {
      Color [][] colors = {{null, Color.BLUE, Color.WHITE}, {Color.BLACK, Color.RED, null}, {Color.GREEN, null, null}};
      invertColors(colors);
      show(colors);                                                 
      String [][] test = {{"A","B","C"},{"D","E","F"},{"G","H","I"}};
      show(test);
      flipUpsideDown(test);
      show(test);
      rotateLeft(test);
      show(test);
      rotateRight(test);
      show(test);
   }  
   
   public static void show(Object [][] grid)
   {
      for(int r = 0; r < grid.length; r++)
      {
         for(int c = 0; c < grid[r].length; c++)
         {
            System.out.print(grid[r][c]+ " ");          
         }
         System.out.println();
      }
      System.out.println();
   }
}
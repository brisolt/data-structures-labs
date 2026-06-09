import java.util.Random;

public class Board
{
   private Cell[][] grid;
   private int mirrorsLeft = 10;

   public Board()
   {
      grid = new Cell[12][12];
      initialize();
   }

   private void initialize()
   {
      for (int row = 0; row < 12; row++)
      {
         for (int col = 0; col < 12; col++)
         {
            grid[row][col] = new Cell('.');
         }
      }
   
      for (int i = 1; i <= 10; i++)
      {
         grid[0][i] = new Cell((char) ('A' + i - 1));
         grid[11][i] = new Cell((char) ('a' + i - 1));
         grid[i][0] = new Cell((char) ('K' + i - 1));
         grid[i][11] = new Cell((char) ('k' + i - 1));
      }
   
      placeMirrors();
   }

   private void placeMirrors()
   {
      Random rand = new Random();
      int count = 0;
      while (count < 10)
      {
         int row = 1 + rand.nextInt(10);
         int col = 1 + rand.nextInt(10);
         if (grid[row][col].getContent() == '.')
         {
            grid[row][col] = new Cell(rand.nextBoolean() ? '/' : '\\');
            count++;
         }
      }
   }

   public String fireLaser(char station)
   {
      Laser laser = new Laser(station);
      return laser.move(grid);
   }

   public boolean guessMirror(int row, int col)
   {
      if (grid[row][col].isMirror() && !grid[row][col].revealed())
      {
         grid[row][col].reveal();
         mirrorsLeft--;
         return true;
      }
      return false;
   }

   public int mirrorsLeft()
   {
      return mirrorsLeft;
   }

   public void display()
   {
      for (int row = 0; row < 12; row++)
      {
         for (int col = 0; col < 12; col++)
         {
            System.out.print(grid[row][col] + " ");
         }
         System.out.println();
      }
   }
   
   public void revealAll()
   {
      for (int row = 1; row <= 10; row++)
      {
         for (int col = 1; col <= 10; col++)
         {
            if (grid[row][col].isMirror())
            {
               grid[row][col].reveal();
            }
         }
      }
   }
}

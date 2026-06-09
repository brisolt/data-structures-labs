public class Laser
{
   private int row, col, dir;
   public static final int UP = 0, RIGHT = 1, DOWN = 2, LEFT = 3;

   public Laser(char station)
   {
      if (station >= 'a' && station <= 'j')
      {
         row = 1;
         col = station - 'a' + 1;
         dir = DOWN;
      }
      else if (station >= 'A' && station <= 'J')
      {
         row = 10;
         col = station - 'A' + 1;
         dir = UP;
      }
      else if (station >= 'k' && station <= 't')
      {
         row = station - 'k' + 1;
         col = 1;
         dir = RIGHT;
      }
      else if (station >= 'K' && station <= 'T')
      {
         row = station - 'K' + 1;
         col = 10;
         dir = LEFT;
      }
   }

   public String move(Cell[][] board)
   {
      while (true)
      {
         switch (dir)
         {
            case UP: row--; 
               break;
            case RIGHT: col++; 
               break;
            case DOWN: row++; 
               break;
            case LEFT: col--; 
               break;
         }
      
         if (row == 0 || row == 11 || col == 0 || col == 11)
         {
            return stationFromPosition(row, col);
         }
      
         char c = board[row][col].getContent();
         if (c == '/')
         {
            if (dir == UP) 
               dir = RIGHT;
            else if (dir == RIGHT) 
               dir = UP;
            else if (dir == DOWN) 
               dir = LEFT;
            else if (dir == LEFT) 
               dir = DOWN;
         }
         else if (c == '\\')
         {
            if (dir == UP) 
               dir = LEFT;
            else if (dir == LEFT) 
               dir = UP;
            else if (dir == DOWN) 
               dir = RIGHT;
            else if (dir == RIGHT) 
               dir = DOWN;
         }
      }
   }

   private String stationFromPosition(int row, int col)
   {
      if (row == 0) 
         return "" + (char)('A' + col - 1);
      if (row == 11) 
         return "" + (char)('a' + col - 1);
      if (col == 0) 
         return "" + (char)('K' + row - 1);
      if (col == 11) 
         return "" + (char)('k' + row - 1);
      return "?";
   }
}

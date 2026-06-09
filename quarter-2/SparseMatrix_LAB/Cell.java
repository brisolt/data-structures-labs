import java.util.*;
public class Cell<anyType>
{

   private int r; // row
   private int c; // column
   private anyType m; // type of data being stored
   
   public Cell(anyType m, int r, int c)
   {
      this.m = m;
      this.r = r;
      this.c = c;
   }
   
   public void setValue(anyType m, int r, int c)
   {
   
      this.m = m;
      this.r = r;
      this.c = c;
   
   }

   public int getRow()
   {
      return r;
   }
   
   public int getCol()
   {
      return c;
   }

   public void setRow(int r)
   {
      this.r = r;
   }
   
   public void setCol(int c)
   {
      this.c = c;
   }
   
   public int getKey(int numCols)
   {
      return (r * numCols) + c;
   }
   
   public anyType getValue()
   {
      return m;
   }
   
   @Override
   public String toString()
   {
      return "" + m;
   }
   
   

}
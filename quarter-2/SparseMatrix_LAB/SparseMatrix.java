import java.util.*;
public class SparseMatrix<anyType> implements Matrixable<anyType>
{

   private LinkedList<Cell<anyType>> list;
   private int numRows, numCols;
   
   public SparseMatrix(int r, int c)
   {
      list = new LinkedList();
      numRows = r;
      numCols = c;
   }
   
   
   public int key(int r, int c) // this is my response to me getting tired of "int index = (r * numCols) + c; !!!
   {
      return (r * numCols) + c;
   }
   
   public int key(Cell<anyType> cell)
   {
      return (cell.getRow() * numCols) + cell.getCol();
   }
   
   

 /** returns the element at row r, col c. 
 *   @param  r    the row location; r >=0 and r is less than the number of rows.
 *   @param  c    the column location; c >=0 and c is less than the number of columns.
 *   @return the element at row r, column c, return null if r or c are invalid.
 */  
   public anyType get(int r, int c) 
   {
      if (r < 0 || r >= numRows || c < 0 || c >= numCols) 
      {
         return null;
      }
      for (Cell<anyType> cell : list) 
      {
         if (key(cell) == key(r, c)) 
         {
            return cell.getValue();
         }
      }
      return null; 
   }


    /** changes the element at row r, col c to a new value, returning the old value that was there. 
    *   @param  r    the row location; r >=0 and r is less than the number of rows.
    *   @param  c    the column location; c >=0 and c is less than the number of columns.
    *   @param  x    a non-null anyType object
    *   @return the element that was at row r, column c before it was changed to x, return null if r or c are invalid.
 */  
   public anyType set(int r, int c, anyType x)
   {
      if (list.size() == 0)
         return null;
      int counter = 0;
      while (! (key(r, c) == key(list.get(counter))) )
      {
         counter++;
      }
         
      anyType removed = (list.get(counter)).getValue();
      list.get(counter).setValue(x, r, c);
      return removed;
      
   }
 /** adds a new element at row r, col c. 
 *   @param  r    the row location; r >=0 and r is less than the number of rows.
 *   @param  c    the column location; c >=0 and c is less than the number of columns.
 *   @param  x    a non-null anyType object
 *   @return true if r and c are valid and the item was added, false if r or c are out-of-bounds with no item added
 */  
   public boolean add(int r, int c, anyType x) {
      if(list.size() > 0) 
      {
         for(int h = 0; h < list.size(); h++)
         {
            if(key(r, c) < key(list.get(h))) 
            {
               list.add(h, new Cell(x, r, c));
               return true;
            }
         }
      }
   
      list.add(new Cell(x, r, c));
      return true;
   } 
 /** removes and returns the element at row r, col c. 
 *   @param  r    the row location; r >=0 and r is less than the number of rows.
 *   @param  c    the column location; c >=0 and c is less than the number of columns.
 *   @return the element that was at row r, column c before it was removed, return null if r or c are invalid.
 */  
   public anyType remove(int r, int c)
   {
   
      if (r > numRows && c > numCols && c < 0 && r < 0)
      {
         return null;
      }
      else
      {
         for (int h = 0 ; h < list.size() ; h++)
         {
            if (key(r, c) == key(list.get(h)))
            {
               anyType removed = list.get(h).getValue();
               list.remove(h);
               return removed;
            }
         }
      }
      return null;
   
   }
 /** returns the number of logical elements added to the matrix. 
 *   @return the number of logical elements added to the matrix.
 */  
   public int size()			//returns # actual elements stored
   {
      return list.size();
   }
      
 /** returns the number of rows in the matrix. 
 *   @return the number of rows in the matrix.
 */  
   public int numRows()		//returns # rows set in constructor
   {
      return numRows;
   }  
      
 /** returns the number of columns in the matrix. 
 *   @return the number of columns in the matrix.
 */  
   public int numColumns()	//returns # cols set in constructor
   {
      return numCols;
   }

/*   Extension methods:
     public boolean contains(anyType x);	//true if x exists in list
     public int[] getLocation(anyType x);	//returns location [r,c] of where x exists in list, null otherwise
     public Object[][] toArray();			//returns equivalent structure in 2-D array form
     public boolean isEmpty();				//returns true if there are no actual elements stored
     public void clear();						//clears all elements out of the list
     
	  public void setBlank(char blank);	   //allows the client to set the character that a blank spot in the array is
														//represented by in String toString()
*/

   public String toString() {
      String ans = "";
   
      for (int h = 0; h < numRows; h++) 
      {
         for (int j = 0; j < numCols; j++) 
         {
            anyType value = null;
            for (Cell<anyType> cell : list)
            {
               if (key(cell) == key(h, j)) 
               {
                  value = cell.getValue();
                  break;
               }
            }
            if (value != null) 
            {
               ans += value + " ";
            } else 
            {
               ans += "- ";
            }
         }
         ans += "\n";
      }
   
      return ans;
   }
}

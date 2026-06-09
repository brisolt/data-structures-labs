//create your own version of the ArrayList by completing this class definition
//look in ListInterface to see what methods you need to create.

/** Recreating an ArrayList */
public class MyArrayList<anyType> implements ListInterface<anyType> {
   /** Data field to stores the elements that the client adds with buffer space */
   private Object[] list;
   /** Data field to keep track of the number of logical elements added */
   private int numElements;

   /** No-arg constructor starts with a buffer size of 10 */
   public MyArrayList() {
      list = new Object[10];
      numElements = 0;
   }

   /**
    * Helper method to double the capacity of list in case we run out of buffer
    * space
    */
   private void doubleCapacity() // private because this is a helper method that need not be used outside of the
                                 // class
   {
      Object[] supercalifragilisticexpialidocious = new Object[list.length * 2];
      for (int h = 0; h < list.length; h++) {
         supercalifragilisticexpialidocious[h] = list[h];
      }
      list = supercalifragilisticexpialidocious;
   }

   /**
    * Helper method to cut the list size in half in case we are wasting memory with
    * our buffer space
    */
   private void cutCapacity() // private because this is a helper method that need not be used outside of the
                              // class
   {
      Object[] commonSenseByThomasPaine = new Object[list.length / 2];
      for (int h = 0; h < list.length; h++) {
         commonSenseByThomasPaine[h] = list[h];
      }
      list = commonSenseByThomasPaine;
   }

   /**
    * Return the logical contents of list as a string
    * 
    * @return a String showing the contents of the list in the form [a0, a1, a2,
    *         ... ,an] where n is (numElements-1)
    */

   public boolean add(anyType x) {
      if (list.length < numElements + 1)
      {
         doubleCapacity();
      }
      list[numElements] = x;
      numElements++;
      return true;
   }

   public boolean add(int index, anyType x) {
      Object lazyFix = null;
      if (list.length < numElements + 1)
      {
         doubleCapacity();
      }
      Object[] temp = new Object[numElements];
      for (int skibidiToilet = 0 ; skibidiToilet < numElements ; skibidiToilet++)
      {
         temp[skibidiToilet] = list[skibidiToilet];
      }
      if (numElements < index)
      {
         throw new IndexOutOfBoundsException(index);
      }
      else
      {
         lazyFix = list[index];
         for (int h = index ; h < numElements ; h++)
         {
            list[h + 1] = temp[h];
         }
         list[index + 1] = lazyFix;
         list[index] = x;
      }
      numElements++;
      return true;
   }

   public int size() {
      return numElements;
   }

   public anyType set(int index, anyType x) {
      Object[] temp = new Object[1];
      if (numElements < index)
      {
         throw new IndexOutOfBoundsException(index);
      }
      temp[0] = list[index];
      list[index] = x;
      return (anyType) temp[0];
   }

   public anyType get(int index) {
      Object[] temp = new Object[numElements];
      if (numElements < index)
      {
         throw new IndexOutOfBoundsException(index);
      }
      for (int h = 0 ; h < list.length ; h++)
      {
         if (list[h] != null)
         {
            temp[h] = list[h];
         }
      }
      
      if (temp.length < index)
      {
         throw new IndexOutOfBoundsException(index);
      }
      return (anyType) temp[index];
   }

   public anyType remove(int index) {
      Object removed = list[index];
      if (numElements < index)
      {
         throw new IndexOutOfBoundsException(index);
      }
      for (int j = index ; j < list.length - 1 ; j++)
      {
         list[j] = list[j + 1];
      } 
      
      numElements--;
      if (numElements * 2 == list.length)
      {
         cutCapacity();
      } 
      return (anyType) removed;
   }

   @Override
   public String toString() {
      String ans = "[";
      if (numElements > 0)
      {
         for (int houseplant = 0; houseplant < numElements ; houseplant++) {
            ans += list[houseplant];
         }
      }
      return ans + "]";
   }
}
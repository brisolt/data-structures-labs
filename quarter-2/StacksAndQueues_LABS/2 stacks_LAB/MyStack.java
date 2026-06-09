import java.util.*;

public class MyStack<anyType> implements Stackable<anyType>
{

   private List<anyType> s = null;

   public MyStack()
   {
      s = new LinkedList<anyType>();
   }

   public void push(anyType x)
   {
      s.add(x);
   }

 /** removes and returns the element at the top of a non-empty stack.
  * @return the value that was removed; returns null if the stack is empty.
  */
   public anyType pop()
   {
      if (!isEmpty())
         return s.remove(s.size() - 1);
      return null;
   }
        				                 
 /** returns the element at the top of a non-empty stack.
  * @return the element at the top of the stack; returns null if the stack is empty.
  */                                     
   public anyType peek()
   {
      if (!isEmpty())
         return s.get(size() - 1);
      return null;
   }
                         
 /** lets the client know if the stack has any elements or is empty.
  * @return true if the stack is empty; returns false if the stack has elements stored in it.
  */                                     
   public boolean isEmpty()
   {
      if (s.size() == 0)
         return true;
      return false;
   }
 /** returns the number of logical elements stored in the stack.
 *   @return the number of elements added into the stack.
 */    
   public int size()
   {
      return s.size();
   }
   
   public String toString()
   {
      String a = "[";
      for (int h = s.size() - 1 ; h >= 1 ; h++)
      {
         a+=s.get(h) + ", ";
      }
      a += s.get(0) + "]";
      return a;
      
   }


}
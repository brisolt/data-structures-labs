/**a linked list container with double-linked nodes - conserves memory (no buffer space)
   Note - if you want a dLinkedList that is also circular, you will not need a tail pointer.
   (The tail of a double-circular list would be known as head's previous pointer.)
   Otherwise, non-circular dLinkedLists are recommended to have an additional data field
   of a tail pointer to get O(1) efficiency for accessing or modifying the last element.
   Also consider an additional data-field to keep track of the number of elements so that 
   the size() method can be done with O(1) efficiency.
   d oberle 12/2021.
*/
public class dLinkedList<anyType> implements ListInterface<anyType>
{
/** Data field: a reference to the first node in the list */
   private dListNode<anyType> head, tail;
   private int numElements;

/**
 * No arg constructor initializes the dLinkedList to an empty list.
 *
 */
   public dLinkedList()
   {
      head = null;
      tail = null;
      numElements = 0;
   }

/**
 * Adds a new element to the front of the LinkedList.
 *
 * @param  x a non-null Object.
 */
   public void addFirst(anyType x)				
   {
      if (head == null)
      {
         head = new dListNode<anyType>(x, null, null);
         tail = head;
      }
      else
      {
         dListNode<anyType> temp = new dListNode<anyType>(x, null, head);
         head.setPrev(temp);
         head = temp;
      }
      numElements++;
   }

/**
 * Adds a new element to the end of the LinkedList.
 *
 * @param  x a non-null Object.
 */
   public void addLast(anyType x)
   {
      if (head == null)
      {
         head = new dListNode<anyType>(x, null, null);
         tail = head;
      }
      else
      {
         dListNode<anyType> curr = new dListNode(x, tail, null);
         tail.setNext(curr);
         tail = curr;
      }
      numElements++;
         
   }

/**
 * Retrieve the first node in the LinkedList if the head is not null
 *
 * @return the value of the first node in the List, or null if the head is null
 */
   public anyType getFirst()
   {
      if (head==null)							//if list is empty
         return null;
      return head.getValue();
   }

/**
 * Retrieve the last node in the LinkedList if the head is not null
 *
 * @return the value of the last node in the List, or null if the head is null
 */
   public anyType getLast()
   {
      if (head == null)
         return null;
      return tail.getValue();
   }

/**
 * Remove the first node in the LinkedList and return its value if the head is not null
 *
 * @return the value of the node removed from the List, or null if the LinkedList is empty
 */
   public anyType removeFirst()
   {
      anyType rem = null;
      if (head==null)				   //if list is empty
         return null;
      if (head.getNext() == null)
      {
         rem = head.getValue();
         head = null;
         return rem;
      }
      else
      {
         rem = head.getValue();
         dListNode<anyType> temp = head.getNext();
         temp.setPrev(null);
         head = temp;
         
      }
      numElements--;
      return rem;
   }

/**
 * Remove the last element of the list and return its value if the list is not empty
 *
 * @return the value of the element removed, or null if the list is empty
 */
   public anyType removeLast()
   {
   
      if (head==null)					//if list is empty
         return null;
      dListNode<anyType> curr = tail;
      anyType rem = curr.getValue();
      if (head == tail)
      {
         head = null;
         tail = null;
      }
      else
      {
         tail = tail.getPrev();
         tail.setNext(null);
      }
      curr.setPrev(null);
      numElements--;
      return rem;
   }

/**
 * Returns the number of logical elements stored in the LinkedList.
 *
 * @return the size of the LinkedList.
 */
   public int size()
   {
      return numElements;
   }

/**
 * Finds the Object that resides at a given index
 *
 * @param index a value such that index is greater or equal to 0 and index is less than size()
 * @return the value stored in the node at the given index, or null if the list is empty or invalid index
 */
   public anyType get(int index)		
   {
      if (index < 0)
         return null;
      if (head == null)
         return null;
      dListNode<anyType> curr = head;
      for (int h = 0 ; h < index ; h++)
         curr = curr.getNext();
      return curr.getValue();						//temporary code to keep the file compiling
   }	

/**
 * Change the Object that resides at a given index to a new value
 *
 * @param index a value such that index is greater or equal to 0 and index is less than size()
 * @param x a non-null Object
 * @return the old value stored in the node at the given index, or null if the list is empty or invalid index
 */
   public anyType set(int index, anyType x)
   {
      anyType rem = null;
      if (head == null)
         return null;
      if (index < 0)
         return null;
      if (index == 0)
         addFirst(x);
      if (index == size() - 1)
      {
         rem = tail.getValue();
         tail = new dListNode(x, tail.getPrev(), null);
         return rem;
      }
      dListNode<anyType> curr = head;
      for (int h = 0 ; h < index ; h++)
         curr = curr.getNext();
      rem = (anyType) curr.getValue();
      curr.setValue(x);
      return rem;
   }	

/**
 * Add a new element at the end of the list
 *
 * @param x a non-null Object
 * @return true
 */
   public boolean add(anyType x)
   {
      addLast(x);
      numElements++;
      return true;			
   }	

/**
 * Add a new element at a given index
 *
 * @param index a value such that index is greater or equal to 0 and index is less than size()
 * @param x a non-null Object
 * @return if the element was added successfully, false if the index is invalid
 */
   public boolean add(int index, anyType x)
   {
      if (head == null && index != 0)
         return false;
      if (index < 0)
         return false;
      dListNode<anyType> curr = head;
      for (int h = 0 ; h < index - 1 ; h++)
         curr = curr.getNext();
      dListNode<anyType> temp = new dListNode<anyType>(x, curr, curr.getNext());
      curr.setNext(temp);
      if (temp.getNext() != null)
         temp.getNext().setPrev(temp);
      else
         tail = temp;
      numElements++;
      return true;			
   }	

/**
 * Remove a node that resides at a given index and return its value
 *
 * @param index a value such that index is greater or equal to 0 and index is less than size()
 * @return the value of the element removed, or null if the list is empty or invalid index
 */
   public anyType remove(int index)		
   {
      anyType rem = null;
      if (head == null)
         return null;
      if (index < 0)
         return null;
      if (index == 0 && (size() - 1 == 0))
      {
         rem = head.getValue();
         if (head.getNext() != null)
         {
            head = head.getNext();
            head.setPrev(null);
         }
         else
            return rem;
      }
      dListNode<anyType> curr = head;
      for (int h = 0 ; h < index - 1 ; h++)
         curr = curr.getNext();
      dListNode<anyType> node = curr.getNext();
      rem = node.getValue();
      
      if (node.getNext() != null)
      {
         curr.setNext(node.getNext());
         node.getNext().setPrev(curr);
      }
      else
      {
         curr.setNext(null);
         tail = curr;
      }
      numElements--;
      return rem;
   }	
	

/**
 * Returns a String of all the elements in the List in the form [a0, a1, a2, . . . , an-1]
 *
 * @return String of all the list elements separated by a comma
 */
 //******************NOTE************************************************************************
 //If you are making a dLinkedList that is also circular, this method will need some modification
 //**********************************************************************************************/
   public String toString()
   {
      String ans = "[";									//start with left bookend						
      dListNode<anyType> current =  head;
      while(current != null)
      {
         ans += current.getValue().toString();
         current = current.getNext();
         if (current != null)							//don't add comma after the last element
            ans += ",";
      }
      ans += "]";											//end with right bookend
      return ans;
   }

/**
 * Finds if the dLinkedList is empty (true) or contains items (false).
 *
 * @return whether or not the dLinkedList is empty.
 */
   public boolean isEmpty()
   {
      if (head == null)
         return true;
      return false;
   }

}
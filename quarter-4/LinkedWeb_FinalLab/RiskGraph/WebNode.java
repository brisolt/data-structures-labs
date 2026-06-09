import java.util.List;
import java.util.ArrayList;
/** Node class for a Linked-Web */
public class WebNode <anyType>
{ 
/** Data field: List of WebNode names that are neighbors (or share borders) with this WebNode */  
   private List<String> neighbors;
   
/** Data field: Generic object of other information we want to store for each WebNode */   
   private anyType value;
   
 /** 2 arg constructor for a WebNode object. 
 * @param  nei  the list of names of the WebNode's neighbors
 * @param  v    the value the WebNode stores
 */
   public WebNode(List<String> nei, anyType v)
   {
      neighbors = nei;
      value = v;
   }
   
 /** 1 arg constructor for a WebNode object that sets the neighbors to a new, but empty ArrayList.
 * @param  v    the value the WebNode stores
 */
   public WebNode(anyType v)
   {
      neighbors = new ArrayList();
      value = v;
   }
   
 /** 0 arg constructor for a WebNode object that sets the neighbors to a new, but empty ArrayList and the value to null.
 */
   public WebNode()
   {
      neighbors = new ArrayList();
      value = null;
   }
   
 /** Finds the number of neighbors or borders that the WebNode has
 * @return  the number of elements in the neighbors list
 */
   public int numNeighbors()
   {
      return neighbors.size();
   }
   
 /** Finds a list of all of the WebNode's neighbors (or borders) in array form
 * @return  an array of all of the WebNode's neighbors
 */
   public String[] getNeighbors()
   {
      String [] ans = new String[neighbors.size()];
      int i=0; 
      for(String name:neighbors)
         ans[i++] = name;
      return ans;
   }
   
 /** Finds a list of all of the WebNode's neighbors (or borders) in ArrayList form
 * @return  the neighbors data-field 
 */
   public List<String> getNeighborsList()
   {
      return neighbors;
   }

 /** Finds the value that the WebNode stores
 * @return  the value data-field
 */
   public anyType getValue()
   {
      return value;
   }
   
 /** Change the WebNode's neighbor list to something new
 * @param  nei a non-null List of neighboring WebNode names
 */
   public void setNeighbors(List<String> nei)
   {
      neighbors = nei;
   }
         
 /** Change the WebNode's value to something new
 * @param  v a non-null generic Object
 */      
   public void setValue(anyType v)
   {
      value = v;
   }
   
 /** Change the WebNode's neighbors and value to something new
 * @param  nei a non-null List of neighboring WebNode names
 * @param  v a non-null generic Object
 */ 
   public void setDataFields(List<String> nei, anyType v)
   {
      neighbors = nei;
      value = v;
   }
   
 /** Adds a neighbor to the WebNode's list of neighbors.
 * @param  n a non-null WebNode name that is not already in the neighbors List
 * @return true if successful, false if n is already in the list of neighbors
 */
   public boolean addNeighbor(String n)
   {
      if(!neighbors.contains(n))
      {
         neighbors.add(n);
         return true;
      }
      return false;
   }
   
 /** Adds a collection of neighbors to the WebNode's list of neighbors.
 * @param  nei a non-null array of WebNode neighbor names not already in the neighbors List
 * @return true if successful, false if they are all already in the list of neighbors
 */
   public boolean addNeighbors(String [] nei)
   {
      int numAdded = 0;
      for(String n:nei)
      {
         if(!neighbors.contains(n))
         {
            neighbors.add(n);
            numAdded++;
         }
      }
      if(numAdded == 0)
         return false;
      return true;
   }

 /** Adds a collection of neighbors to the WebNode's list of neighbors.
 * @param  nei a non-null List of WebNode neighbor names not already in the neighbors List
 * @return true if successful, false if they are all already in the list of neighbors
 */
   public boolean addNeighbors(List<String> nei)
   {
      int numAdded = 0;
      for(String n:nei)
      {
         if(!neighbors.contains(n))
         {
            neighbors.add(n);
            numAdded++;
         }
      }
      if(numAdded == 0)
         return false;
      return true;
   }

 /** Removes a neighbor (n) from the WebNode's list of neighbors.
 * @param  n a non-null WebNode name that resides in the neighbors List
 * @return true if successful, false if n is not in the list of neighbors
 */
   public boolean removeNeighbor(String n)
   {
      if(neighbors.contains(n))
      {
         neighbors.remove(n);
         return true;
      }
      return false;
   }
   
 /** Finds if the WebNode has a particular name in its list of neighbors.
 * @param  n a non-null WebNode name
 * @return true if n is found in its neighbors List, false if n is not in the list of neighbors
 */
   public boolean isBordering(String n)
   {
      return (neighbors.contains(n));
   }

 /** Returns a String of the Territoy name, a list of its neighbors (bordering Territories) and value.
 * In the form of: 
 *  NORTH-WEST-TERRITORY, BORDERS:[ALASKA, ALBERTA, ONTARIO, GREENLAND]
 *  OWNER: NONE, NUMARMIES: 0 (value information dependent on what the generic anyType is)
 *
 * @return String of formatted WebNode data fields
 */
   public String toString()
   {
      String ans = "BORDERS:" + neighbors + "\n";
      ans += value;
      return ans;
   }
}
import java.util.List;
/** Interface for a Linked-Web */
public interface Webable<anyType>
{
/** Finds the number of Territories in the Linked-Web (a List of WebNodes).
 * @return  the size of the Linked-Web.
 */
   public int size();

/** Clears all elements out of the Linked-Web (a List of WebNodes).
 */
   public void clear();   

/** Sees if the board contains a WebNode with a particular name.
 * @param  n a non-null WebNode name.
 * @return true n is found in the Linked-Web, false if n is not found in the List.
 */
   public boolean containsName(String n);
   
/** Finds the WebNode that has a given name.
 * @param  n a non-null WebNode name that is in the Linked-Web (a List of WebNodes).
 * @return the WebNode in the List that has the name n, returns null if n is not found in the List.
 */
   public WebNode get(String n);

/** Finds if two WebNode names are neighbors (share a border).
 * @param  n a non-null WebNode name that is in the Linked-Web (a List of WebNodes).
 * @param  b a non-null WebNode name that is in the Linked-Web.
 * @return true if the WebNode with name n is a neighbor of the WebNode with the name b.
 */
   public boolean areNeighbors(String n, String b); 

/** Adds a WebNode to the Linked-Web (a List of WebNodes).
 * @param  n a non-null WebNode name that is not already in the Linked-Web.
 * @param  nei a non-null List of WebNode names, representing the neighbors of the WebNode with the name n.
 * @param  v a generic Object for the other information we want the WebNode to store.
 * @return true if the WebNode is added correctly, false if there already exists a WebNode with that name in the Linked-Web.
 */
   public boolean add(String n, List<String> nei, anyType v);
   
/** removes a WebNode with a particular name if there is one with that name on the board.
 * @param  n a non-null WebNode name that exists in the Linked-Web (a List of WebNodes).
 * @return the WebNode that was successfully removed, returns null if there is no WebNode with that name in the Linked-Web.
 */ 
   public WebNode remove(String n);
   
/** Changes a WebNode with a particular name to have a new set of neighbors and value.
 * @param  n a non-null WebNode name that is already in the Linked-Web (a List of WebNodes).
 * @param  nei a non-null List of WebNode names, representing the neighbors of the WebNode with the name n.
 * @param  v a generic Object for the other information we want the WebNode to store.
 * @return the old WebNode if changed correctly, false if there is no WebNode with that name in the Linked-Web.
 */
   public WebNode set(String n, List<String> nei, anyType v);
   
 /** Adds a collection of neighbors to a particular WebNode's list of neighbors.
 * @param  n a non-null WebNode name that exists in the WebNode List(board).
 * @param  nei a non-null List of WebNode names, representing the neighbors of the WebNode with the name n.
 * @return true if successful, false if they are all already in the list of neighbors.
 */
   public boolean addNeighbors(String n, List<String>nei);
   
 /** Finds the collection of all Territories in standard array form.
 * @return a standard array of all Territories in the Linked-Web (a List of WebNodes).
 */
   public Object[] toArray();
   
/** Returns a String of all the Territories in the List (board) with one per-line, marking neighbors that do not have a matching WebNode name with *.
 * In the form of: 
 *  NORTH-WEST-TERRITORY, BORDERS:[ALASKA, ALBERTA, ONTARIO, GREENLAND]
 *  OWNER: NONE, NUMARMIES: 0 (value information dependent on what the generic anyType is)
 *
 * @return String of all formatted Territories in the List (board), marking non-matching neighbors with *.
 */
   public String showUnlinked();
}
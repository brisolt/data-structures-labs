import java.io.*;
/**a binary-search-tree container d oberle 10/2021.  */  
public class Tree
{
/** Data field: a reference to the first node of the tree. */
   private TreeNode theRoot;
   private int numElements = 0;

/** No arg constructor initializes and empty tree. */   
   public Tree()
   {
      theRoot = null;
   }
   
/**Adds a new element to the tree such that the tree is still an ordered Binary Search Tree.
 * @param  x a non-null Comparable Object.
 */   
   public void add(Comparable x)
   {
      theRoot = addHelper(theRoot, x);
      numElements++;
   }
  
/**Helper method for add(x).
 * @param   root is the root of a tree (or subtree for recursive calls). 
 * @param   x a non-null Comparable Object.   
 * @return  the root of the ordered binary search tree after x has been added.
 */    
   private TreeNode addHelper(TreeNode root, Comparable x)
   {
      if (root == null) // base case: found the spot to insert
      {
         return new TreeNode(x, null, null);
      }
   
      if (x.compareTo(root.getValue()) < 0) // go left if x is smaller
      {
         root.setLeft(addHelper(root.getLeft(), x));
      }
      else // go right if x is greater or equal
      {
         root.setRight(addHelper(root.getRight(), x));
      }
   
      return root; // return the unchanged (or modified) root
   }/**Removes an element from the tree such that the tree is still an ordered Binary Search Tree.
 * @param  x a non-null Comparable Object.
 */   
   public void remove(Comparable x)
   {
      theRoot = removeHelper(theRoot, x);
      numElements--;
   }
   
/**Helper method for remove(x).
 * @param   root is the root of a tree (or subtree for recursive calls).  
 * @param   x a non-null Comparable Object. 
 * @return  the root of the ordered binary search tree after x has been removed.
 */   
   private TreeNode removeHelper(TreeNode root, Comparable x)
   {
      if (root == null)
         return null;
   
      if (x.compareTo(root.getValue()) < 0)
      {
         root.setLeft(removeHelper(root.getLeft(), x));
      }
      else if (x.compareTo(root.getValue()) > 0)
      {
         root.setRight(removeHelper(root.getRight(), x));
      }
      else
      {
         if (root.getLeft() == null)
         {
            return root.getRight();
         }
         else if (root.getRight() == null)
         {
            return root.getLeft();
         }
      
         TreeNode current = root.getLeft();
         while (current.getRight() != null)
         {
            current = current.getRight();
         }
      
         root.setValue(current.getValue());
         root.setLeft(removeHelper(root.getLeft(), current.getValue()));
      }
      return root;
   }/** Displays  the elements of the tree such that they are displayed in prefix order. */  
   public void showPreOrder()
   {
      preOrderHelper(theRoot);
      System.out.println();  
   }
   
/**Helper method for showPreOrder().
 * Because the process is recursive and needs to continue by sending subtrees as the next root to process.
 * @param   root is the root of a tree (or subtree for recursive calls).  
 */   
   private void preOrderHelper(TreeNode root)
   {
      if (root == null)
         return;
      System.out.print(root.getValue() + " ");
      preOrderHelper(root.getLeft());
      preOrderHelper(root.getRight());
   }   
/** Displays  the elements of the tree such that they are displayed in infix order. */ 
   public void showInOrder()
   {
      inOrderHelper(theRoot);
      System.out.println();
   }

/**Helper method for showInOrder().
 * Because the process is recursive and needs to continue by sending subtrees as the next root to process.
 * @param   root is the root of a tree (or subtree for recursive calls).  
 */   
   private void inOrderHelper(TreeNode root)   
   {
      if(root!=null)
      {
         inOrderHelper(root.getLeft());
         System.out.print(root.getValue() + " ");    
         inOrderHelper(root.getRight());
      }
   }
      
/** Displays  the elements of the tree such that they are displayed in postfix order. */ 
   public void showPostOrder()
   {
      postOrderHelper(theRoot);
      System.out.println();   
   }
   
/**Helper method for showPostOrder(). 
 * Because the process is recursive and needs to continue by sending subtrees as the next root to process.
 * @param   root is the root of a tree (or subtree for recursive calls).  
 */   
   private void postOrderHelper(TreeNode root)
   {
      if (root == null)
         return;
      postOrderHelper(root.getLeft());
      postOrderHelper(root.getRight());
      System.out.print(root.getValue() + " ");
   }
   
/**Searches for an element in the tree.
 * @param   x a non-null Comparable Object.
 * @return  true if x is found; false if x is not found in the tree
 */    
   public boolean contains(Comparable x)
   {
      if (searchHelper(theRoot, x)==null)
         return false;
      return true;
   }

/**Helper method for contains(x).
 * Because  the process is recursive and needs to continue by sending subtrees as the next root to process.
 * @param   root is the root of a tree (subroots for recursive calls).
 * @param   x a non-null Comparable Object.
 * @return  a pointer to the TreeNode that contains the value x; returns null if not found
 */   
   private TreeNode searchHelper(TreeNode root, Comparable x)
   {
      // if (root == null) // case 1: if tree is empty, return null
   //          return null; // case 2: if the recurring tree's child doesn't exist after traversal, return null as the value does not exist within the tree
   //       
   //       if (x.compareTo(root.getValue()) < 0) // if less than left child
   //       {
   //          root = searchHelper(root.getLeft(), x);
   //       }
   //       
   //       if (x.compareTo(root.getValue()) > 0) // if greater than left child, bla, bla, bla
   //       {
   //          root = searchHelper(root.getRight(), x);
   //       }
   //       
   //       if (x.compareTo(root.getValue()) == 0) // we found it!!!
   //          return root;
   //       
   //       return null;     //NO LONGER temporary return statement, im using this.
   
      if (root == null) // base
         return null;
      if (root.getValue().equals(x))
      {
         return root;
      }
      else if (root.getValue().compareTo(x) > 0)
      {
         return searchHelper(root.getLeft(), x);
      }
      return searchHelper(root.getRight(), x);
   
   }
   
/**Helper method for removeHelper(root, x).
 * Because  the process is recursive and needs to continue by sending subtrees as the next root to process.
 * @param   root is the root of a tree (subroots for recursive calls).
 * @param   x a non-null Comparable Object.
 * @return  a pointer to the parent of the node that contains the value x; returns null if not found
 */    
   private TreeNode searchParent(TreeNode root, Comparable x)
   {
      if (root == null)
         return null;
   
      if ((root.getLeft() != null && x.compareTo(root.getLeft().getValue()) == 0) ||
       (root.getRight() != null && x.compareTo(root.getRight().getValue()) == 0))
      {
         return root;
      }
   
      TreeNode leftParent = searchParent(root.getLeft(), x);
      if (leftParent != null)
         return leftParent;
   
      return searchParent(root.getRight(), x);
   }
      
    
/**Helper method for removeHelper(root, x).
 * @param   root is the root of a tree.
 * @return  true if root has no children; returns false if root has 1 or 2 children
 */ 
   private boolean isLeaf(TreeNode root)
   {
   
      // ok, question. the word choice is very interesting, because in most methods it specifies the subtree as for recursive calls only, but in this one it does not. does that imply that this is only checking one? if so, das easy
   
      if (root.getLeft() == null && root.getRight() == null)
         return true;
      return false;     //yeah im repurposing this temporary statement. thanks
   }
      
/**Helper method for removeHelper(root, x).
 * @param   root is the root of a tree.
 * @return  true if root has exactly one child; returns false if root has 0 or 2 children
 */
   private boolean oneKid(TreeNode root)
   {
      if ((root.getLeft() == null && root.getRight() != null) || (root.getLeft() != null && root.getRight() == null))
         return true;
      return false;     //temporary return statement to keep things compiling
   }
      
/**Returns the number of logical elements stored in the tree.
 * @return the number of nodes in the tree.
 */ 
   public int size()
   {
      return sizeHelper(theRoot);
   }
   
/**Helper method for size().
 * Because  the process is recursive and needs to continue by sending subtrees as the next root to process.
 * @param   root is the root of a tree (or subtree for recursive calls). 
 * @return  the size of the tree that starts at root 
 */    
   private int sizeHelper(TreeNode root)
   {
   // numElements is size thingy
   // jk
   
      if (root == null)
         return 0;
      return 1 + sizeHelper(root.getLeft()) + sizeHelper(root.getRight());      
   
   }

/**Returns the number of levels in the tree.  
 * An empty tree is height -1.  A 1-node tree is height 0.
 * A 2-node tree and a balanced 3-node tree are height 1.
 * @return the height/depth/number of levels of the tree.
 */          
   public int height()
   {
      return heightHelper(theRoot);
   }

/**Helper method for height().
 * Because  the process is recursive and needs to continue by sending subtrees as the next root to process.
 * @param   root is the root of a tree (or subtree for recursive calls). 
 * @return the height/depth/number of levels of the tree that starts at root.
 */   
   public int heightHelper(TreeNode root)
   {
   
      if (root == null)
         return -1;
      return 1 + Math.max(heightHelper(root.getLeft()), heightHelper(root.getRight()));
   
   
   }
   
/**EXTRA CREDIT: returns true if p is an ancestor of c.
 * @param   root is the root of a tree (or subtree for recursive calls). 
 * @param   p a non-null Comparable Object that can be found in the tree. 
 * @param   c a non-null Comparable Object that can be found in the tree.  
 * @return  true if p is an ancestor of c; return false if not or one/both can not be found in the tree.
 */    
   private boolean isAncestorHelper(TreeNode root, Comparable p, Comparable c)
   {
   //************COMPLETE THIS METHOD*****************************   
      return false;     //temporary return statement to keep things compiling
   }
   public boolean isAncestor(Comparable p, Comparable c)
   {
      return isAncestorHelper(theRoot, p, c);
   }
   
/**EXTRA CREDIT: displays all elements of the tree at a particular depth/level/height.
 * level 0 will show the root.  level 1 will show all elements that are children of the root.
 * A level that is less than 0 or greater than the max depth will display nothing.
 * @param   root is the root of a tree. 
 * @param   level is the depth in which you want to see all the elements of. 
 */ 
   private void printLevelHelper(TreeNode root, int level)
   {
      
   }
   public void printLevel(int level)
   {
      printLevelHelper(theRoot, level);
   }
 
/**Helper method for toString().
 * @param   root is the root of a tree (or subtree for recursive calls). 
 */ 
   private String inOrderHelper2(TreeNode root)   
   {
      if(root==null)
      {
         return "";
      }
      else
      {
         return inOrderHelper2(root.getLeft()) + (root.getValue() + ", ") + inOrderHelper2(root.getRight());
      }
   }

/**Returns a String of all the elements in the tree in the form [a1, a2, a3, . . . , an] in order
 * @return String of all the in-oder tree elements separated by a comma
 */
   @Override
   public String toString()
   {
      String temp=inOrderHelper2(theRoot);
      if(temp.length() > 1)
         temp = temp.substring(0, temp.length()-2);
      return "[" + temp + "]";
   }
}
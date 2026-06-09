import java.util.*;

public class MyQueue<anyType> implements Queueable<anyType>, Iterable<anyType> {

    List<anyType> s = null;
    
    public MyQueue()
    {
      s = new LinkedList<anyType>();
    }

    public boolean isEmpty() {
        if (s.size() == 0)
            return true;
        return false;
    }

    /**
     * add x to the end of the queue.
     * precondition: queue is [a1, a2, ..., an].
     * postcondition: queue is [a1, a2, ..., an, x].
     * 
     * @param x a non-null E object.
     */
    public void add(anyType x) {
        s.add(x);
    }

    /**
     * removes and returns the element at the front of a non-empty queue.
     * precondition: queue is [a1, a2, ..., an].
     * postcondition: queue is [a2, ..., an]; returns a1.
     * 
     * @return the value that was removed; returns null if the queue is empty.
     */
    public anyType remove() {
        anyType r = null;
        if (!isEmpty())
            r = s.remove(0);
        return r;
    }

    /**
     * returns the element at the front of a non-empty queue.
     * precondition: queue is [a1, a2, ..., an].
     * postcondition: returns a1.
     * 
     * @return the element at the front of the queue; returns null if the queue is
     *         empty.
     */
    public anyType peek() {
        if (!isEmpty())
            return s.get(0);
        return null;
    }

    /**
     * returns the element at the back of a non-empty queue.
     * precondition: queue is [a1, a2, ..., an].
     * postcondition: returns an.
     * 
     * @return the element at the back of the queue; returns null if the queue is
     *         empty.
     */
    public anyType getLast() {
        if (!isEmpty())
            return s.get(s.size() - 1);
        return null;
    }

    /**
     * returns the number of logical elements stored in the queue.
     * 
     * @return the number of elements added into the queue.
     */
    public int size() {
        return s.size();
    }

    /**
     * clears the contents ot the queue, leaving it empty
     */
    public void clear() {
        s.clear();
    }

    @Override
    public Iterator<anyType> iterator() { // i really dont get this
        return new Iterator<anyType>() 
        {
            private int index = 0;

            @Override
            public boolean hasNext()
            {
                return index < s.size();
            }

            @Override
            public anyType next() 
            {
                if (!hasNext())
                    return null;
                return s.get(index++);
            }
        };
     }
    public String toString() {
        if (!isEmpty())
        {
        String r = "[";
        for (int i = 0; i < s.size() - 1; i++) {
            r += s.get(i) + ", ";
        }
        r += s.get(s.size() - 1) + "]";
        return r;
        }
        return "[]";
    }

}
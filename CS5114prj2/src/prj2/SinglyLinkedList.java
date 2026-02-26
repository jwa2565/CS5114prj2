// Virginia Tech Honor Code Pledge:
//
// As a Hokie, I will conduct myself with honor and integrity at all times.
// I will not lie, cheat, or steal, nor will I accept the actions of those who
// do.
// -- Joseph Amaya: 905425401

package prj2;

/**
 * This is a basic implementation of a linked list
 *
 * @author Mark Wiggans (mmw125)
 * @version 4/14/2015
 * @author Christina Olk (colk)
 * @version 9.4.15
 * @author Grace Fields
 * @version 10.26.15
 * @author Jamal Ahmad (jamal93)
 * @version 10/15/2016
 * @author Margaret Ellis (maellis1)
 * @version 03/16/2017
 * @author JW Lee (jiayiw6)
 * @version 10/14/2019
 * @param <E>
 *            This is the type of object that this class will store
 */

public class SinglyLinkedList<E>
    implements LList<E>
// implements Comparable<DataPoint>
{

    private MonthComparator monthComparer;
    private ChannelComparator channelComparer;
    private ReachEngagementComparator reachComparer;
    private TradEngagementComparator traditionalComparer;
    private Node<E> head;

    // the size of the linked list
    private int size;

    /**
     * Static list for storing the options used for sorting
     */
    static public final String[] SORT_OPTIONS = { "Month", "Channel Name",
        "Traditional Engagement Rate", "Reach Engagement Rate" };

    /**
     * Creates a new LinkedList object
     */
    public SinglyLinkedList()
    {
        head = null;
        size = 0;
        monthComparer = new MonthComparator();
        channelComparer = new ChannelComparator();
        reachComparer = new ReachEngagementComparator();
        traditionalComparer = new TradEngagementComparator();

    }


    /**
     * Gets the number of elements in the list
     *
     * @return the number of elements
     */
    @Override
    public int size()
    {
        return size;
    }


    /**
     * Adds the object to the position in the list
     *
     * @precondition obj cannot be null
     * @param index
     *            where to add the object
     * @param obj
     *            the object to add
     * @throws IndexOutOfBoundsException
     *             if index is less than zero or greater than size
     * @throws IllegalArgumentException
     *             if obj is null
     */
    @Override
    public void add(int index, E obj)
    { //////////////////////////////////
      // check if the object is null
        if (obj == null)
        {
            throw new IllegalArgumentException("Object is null");
        }

        // check if the index is out of bounds
        if ((index < 0) || (index > size()))
        {
            throw new IndexOutOfBoundsException("Index is out of bounds");
        }

        Node<E> current = head;

        // empty stack case
        if (isEmpty())
        {
            head = new Node<E>(obj);
        }

        // all other cases
        else
        {
            if (index == 0)
            {
                Node<E> newNode = new Node<E>(obj);
                newNode.setNext(head);
                head = newNode;
            }
            else
            {
                int currentIndex = 0;
                while (current != null)
                {
                    if ((currentIndex + 1) == index)
                    {
                        Node<E> nextNext = current.next();
                        Node<E> newNode = new Node<E>(obj);
                        current.setNext(newNode);
                        newNode.setNext(nextNext);

                    }
                    current = current.next();
                    currentIndex++; // FIX 1!!!!!!!!!!!!!!!!!!!!!!!!!!!!
                }
            }
        }
        size++;
    }


    /**
     * Adds the object to the end of the list.
     *
     * @precondition obj cannot be null
     * @param obj
     *            the object to add
     * @throws IllegalArgumentException
     *             if obj is null
     */
    @Override
    public void add(E obj)
    { ////////////////////////////////////////////
      // check if the object is null
        if (obj == null)
        {
            throw new IllegalArgumentException("Object is null");
        }

        Node<E> current = head;

        // empty stack case
        if (isEmpty())
        {
            head = new Node<E>(obj);
        }

        // other cases
        else
        {
            while (current.next() != null)
            {
                current = current.next();
            }
            current.setNext(new Node<E>(obj));
        }
        size++;
    }


    /**
     * Checks if the array is empty
     *
     * @return true if the array is empty
     */
    @Override
    public boolean isEmpty()
    {
        return (size == 0);
    }


    /**
     * Removes the first instance of the given object from the list
     *
     * @param obj
     *            the object to remove
     * @return true if successful
     */
    @Override
    public boolean remove(E obj)
    { ////////////////////////////////////
        Node<E> current = head;

        // account for matching head
        if ((null != head) && (obj.equals(current.getData())))
        {
            head = head.next();
            size--;
            return true;
        }

        // account for 2+ size
        while (size() >= 2 && (current.next() != null))
        {
            if ((obj.equals(current.next().getData())))
            {
                if (current.next().next() != null)
                {
                    current.setNext(current.next().next());
                }
                else
                {
                    current.setNext(null); // Fix 3!!!!!!!!!!!!!!!!!!!!!!!!!!!!
                }
                size--;
                return true;
            }
            current = current.next();
        }

        /*
         * while (size() >= 2 && (current != null)) { if
         * ((obj.equals(current.data))) { if (current.next != null) {
         * current.setNext(current.next); } size--; return true; } current =
         * current.next; }
         */

        // this accounts for the isEmpty case or the object does not exist
        return false;
    }


    /**
     * Removes the object at the given position
     *
     * @param index
     *            the position of the object
     * @return true if the removal was successful
     * @throws IndexOutOfBoundsException
     *             if there is not an element at the index
     */
    @Override
    public boolean remove(int index)
    {
        // if the index is invalid
        if (index < 0 || head == null)
        {
            throw new IndexOutOfBoundsException("Index is out of bounds");
        }
        else
        {
            Node<E> current = head;
            int currentIndex = 0;

            if (index == 0) // Fix 4 !!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!
            {
                head = head.next();
                size--;
                return true;
            }

            while (current.next() != null)
            {
                if ((currentIndex + 1) == index)
                {
                    Node<E> newNext = current.next().next();
                    current.setNext(newNext);
                    size--;
                    return true;
                }
                current = current.next();
                currentIndex++;
            }

            // if the element was never found, this also handles empty case
            throw new IndexOutOfBoundsException("Index is out of bounds");
        }
    }


    /**
     * Gets the object at the given position
     *
     * @param index
     *            where the object is located
     * @return The object at the given position
     * @throws IndexOutOfBoundsException
     *             if no node at the given index
     */
    @Override
    public E get(int index)
    {
        Node<E> current = head;
        int currentIndex = 0;
        E data = null;
        while (current != null)
        {
            if (currentIndex == index)
            {
                data = current.getData();
            }
            currentIndex++;
            current = current.next();
        }

        // check if the data was null...
        if (data == null)
        {
            // ... if so throw an exception
            throw new IndexOutOfBoundsException("Index exceeds the size.");
        }
        return data;
    }


    /**
     * Checks if the list contains the given object
     *
     * @param obj
     *            the object to check for
     * @return true if it contains the object
     */
    @Override
    public boolean contains(E obj)
    {
        Node<E> current = head;
        while (current != null)
        {
            if (obj.equals(current.getData()))
            {
                return true;
            }
            current = current.next();
        }

        return false;
    }


    /**
     * Removes all of the elements from the list
     */
    @Override
    public void clear()
    {
        // make sure we don't call clear on an empty list
        if (head != null)
        {
            head.setNext(null);

            head = null;
            size = 0; // Fix 2!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!
        }

    }


    /**
     * Gets the last time the given object is in the list
     *
     * @param obj
     *            the object to look for
     * @return the last position of it. -1 If it is not in the list
     */
    @Override
    public int lastIndexOf(E obj)
    {
        int lastIndex = -1;
        Node<E> current = head;
        int currentIndex = 0;
        while (current != null)
        {
            if (obj.equals(current.getData()))
            {
                lastIndex = currentIndex;
            }
            currentIndex++;
            current = current.next();

        }
        return lastIndex;
    }

    /**
     * Returns a string representation of the list If a list contains A, B, and
     * C, the following should be returned "{A, B, C}" (Without the quotations)
     *
     * @return a string representing the list
     */
    // @Override
    /*
     * public String toString() { String result = "{"; Node<E> current = head;
     * while (current != null) { result += "" + current.getData(); current =
     * current.next(); if (current != null) { result += ", "; } } result += "}";
     * return result; }
     */

    /**
     * Returns an array representation of the list If a list contains A, B, and
     * C, the following should be returned {A, B, C}, If a list contains A, B,
     * C, and C the following should be returned {A, B, C, C}
     *
     * @return an array representing the list
     */
    /*
     * public Object[] toArray() { Object[] array = new Object[this.size()];
     * Node<E> current = head; int count = 0; while (current != null) {
     * array[count] = current.getData(); current = current.next(); count++; }
     * return array; }
     */


    /**
     * Returns true if both lists have the exact same contents in the exact same
     * order
     *
     * @return a boolean of whether two lists have the same contents, item per
     *             item and in the same order
     */
    @Override
    public boolean equals(Object obj)
    {
        if (obj == this)
        {
            return true;
        }
        if (obj == null)
        {
            return false;
        }
        if (this.getClass() == obj.getClass())
        {
            @SuppressWarnings("unchecked")
            SinglyLinkedList<E> other = ((SinglyLinkedList<E>)obj);
            if (other.size() == this.size())
            {
                Node<E> current = head;
                Node<E> otherCurrent = other.head;
                while (current != null)
                {
                    if (!current.getData().equals(otherCurrent.getData()))
                    {
                        return false;
                    }
                    current = current.next();
                    otherCurrent = otherCurrent.next();
                }
                return true;
            }
        }

        return false;
    }


    /**
     * Gets the last time the given object is in the list
     *
     * @param nodeToInsert
     *            the node we're inserting
     * @param option
     *            the way we want to sort
     */
    private void insertInOrder(Node<E> nodeToInsert, String option)
    {
        E other = nodeToInsert.getData();
        Node<E> currentNode = head;
        Node<E> previousNode = null;

        // locate insertion point
        if (option.equals(SORT_OPTIONS[0])) // Month
        {
            DataPoint item = (DataPoint)other;

            while ((currentNode != null) && (monthComparer
                .compare(item, (DataPoint)currentNode.getData())) > 0)
            {
                previousNode = currentNode;
                currentNode = currentNode.next();
            }
        }
        // locate insertion point
        else if (option.equals(SORT_OPTIONS[1])) // Channel Name
        {
            InfluencerEngagementRate item = (InfluencerEngagementRate)other;

            while ((currentNode != null) && (channelComparer.compare(
                item,
                (InfluencerEngagementRate)currentNode.getData())) > 0)
            {
                previousNode = currentNode;
                currentNode = currentNode.next();
            }
        }
        // locate insertion point
        else if (option.equals(SORT_OPTIONS[2])) // Traditional Engagement Rate
        {
            InfluencerEngagementRate item = (InfluencerEngagementRate)other;

            while ((currentNode != null) && (traditionalComparer.compare(
                item,
                (InfluencerEngagementRate)currentNode.getData())) > 0)
            {
                previousNode = currentNode;
                currentNode = currentNode.next();
            }
        }
        // locate insertion point
        else if (option.equals(SORT_OPTIONS[3])) // Reach Engagement Rate
        {
            InfluencerEngagementRate item = (InfluencerEngagementRate)other;

            while ((currentNode != null) && (reachComparer.compare(
                item,
                (InfluencerEngagementRate)currentNode.getData())) > 0)
            {
                previousNode = currentNode;
                currentNode = currentNode.next();
            }
        }

        // Make insertion
        if (previousNode != null)
        {
            previousNode.setNext(nodeToInsert);
            nodeToInsert.setNext(currentNode);
        }

        else // insert at the beginning
        {
            nodeToInsert.setNext(head);
            head = nodeToInsert;
        }

    }


    // ----------------------------------------------------------
    /**
     * Sorts using an insertion sort.
     * 
     * @param sortOption
     *            The specified sort option as a String
     */
    public void insertionSort(String sortOption)
    {
        if (size > 1) // break chain into 2 pieces: sorted and unsorted
        {
            Node<E> unsortedPart = head.next();
            Node<E> sortedPart = head;
            sortedPart.setNext(null);

            while (unsortedPart != null)
            {
                Node<E> nodeToInsert = unsortedPart;
                unsortedPart = unsortedPart.next();
                insertInOrder(nodeToInsert, sortOption);
            }
        }
    }

}

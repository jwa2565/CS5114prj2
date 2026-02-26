// Virginia Tech Honor Code Pledge:
//
// As a Hokie, I will conduct myself with honor and integrity at all times.
// I will not lie, cheat, or steal, nor will I accept the actions of those who
// do.
// -- Joseph Amaya: 905425401

package prj2;

import prj2.Node;

/**
 * This represents a node in a singly linked list. This node stores data along
 * with having a pointer to the next node in the list
 *
 * @param <D>
 *            This is the type of object that this class will store
 * @author Mark Wiggans (mmw125)
 * @author Christina Olk (colk)
 * @author maellis1
 * @author Jamal Ahmad (jamal93)
 * @author Margaret Ellis (maellis1)
 * @author JW Lee (jiayiw6)
 * @version 4/14/2015
 * @version 9.4.15
 * @version 10.29.15
 * @version 10/15/2016
 * @version 03/17/2017
 * @version 10/14/2019
 */
public class Node<D>
{

    // The data element stored in the node.
    private D data;

    // The next node in the sequence.
    private Node<D> next;

    /**
     * Creates a new node with the given data
     *
     * @param d
     *            the data to put inside the node
     */
    public Node(D d)
    {
        data = d;
    }


    /**
     * Sets the node after this node
     *
     * @param n
     *            the node after this one
     */
    public void setNext(Node<D> n)
    {
        next = n;
    }


    /**
     * Gets the next node
     *
     * @return the next node
     */
    public Node<D> next()
    {
        return next;
    }


    /**
     * Gets the data in the node
     *
     * @return the data in the node
     */
    public D getData()
    {
        return data;
    }
}

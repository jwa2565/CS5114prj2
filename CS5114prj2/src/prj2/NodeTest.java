// Virginia Tech Honor Code Pledge:
//
// As a Hokie, I will conduct myself with honor and integrity at all times.
// I will not lie, cheat, or steal, nor will I accept the actions of those who
// do.
// -- Joseph Amaya: 905425401

package prj2;


import student.TestCase;

// -------------------------------------------------------------------------
/**
 * Class for testing Node.
 * 
 */
public class NodeTest
    extends TestCase
{

    private Node<String> testNode;

    // ----------------------------------------------------------
    /**
     * Sets up the Node test class.
     */
    public void setUp()
    {
        testNode = new Node<String>("Joseph");
    }


    // ----------------------------------------------------------
    /**
     * Tests the getData method of Node.
     */
    public void testGetData()
    {
        assertEquals("Joseph", testNode.getData());

    }


    // ----------------------------------------------------------
    /**
     * Tests the setNext method of Node.
     */
    public void testSetNext()
    {
        assertNull(testNode.next());
        Node<String> nextNode = new Node<String>("Amaya");
        testNode.setNext(nextNode);

        assertEquals(nextNode, testNode.next());
        assertEquals("Amaya", testNode.next().getData());
    }
}

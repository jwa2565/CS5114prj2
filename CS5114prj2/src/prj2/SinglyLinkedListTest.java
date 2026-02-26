// Virginia Tech Honor Code Pledge:
//
// As a Hokie, I will conduct myself with honor and integrity at all times.
// I will not lie, cheat, or steal, nor will I accept the actions of those who
// do.
// -- Joseph Amaya: 905425401

package prj2;

import org.junit.Test;
import student.TestCase;

// -------------------------------------------------------------------------
/**
 * Tests the SinglyLinkedList class.
 * 
 */
public class SinglyLinkedListTest
    extends TestCase
{

    private SinglyLinkedList<DataPoint> testList;
    private SinglyLinkedList<DataPoint> testList2;

    // ~ Fields ................................................................

    // ~ Constructors ..........................................................
    /**
     * Setup() the test
     */
    public void setUp()
    {
        testList = new SinglyLinkedList<DataPoint>();
        testList2 = new SinglyLinkedList<DataPoint>();

        DataPoint point1 = new DataPoint(
            1,
            "aafootball",
            "allaboutfootball",
            "ES",
            "Sports",
            22876452,
            333,
            4650272,
            518,
            170095);
        testList.add(0, point1);

        DataPoint point2 = new DataPoint(
            2,
            "fashion22",
            "fitnessandfashion",
            "US",
            "Fashion",
            43048545,
            692,
            3566876,
            475,
            228755);
        testList.add(point2);

        DataPoint point3 = new DataPoint(
            1,
            "fashion22",
            "fitnessandfashion",
            "US",
            "Fashion",
            43048545,
            692,
            3566876,
            475,
            228755);
        testList.add(point3);
    }

    // ~Public Methods ........................................................


    /**
     * Tests InsertionSort().
     */
    @Test
    public void testInsertionSort()
    {
        assertEquals(3, testList.size());

        assertEquals(1, testList.get(0).getMonth());
        assertEquals("aafootball", testList.get(0).getUsername());

        assertEquals(2, testList.get(1).getMonth());
        assertEquals("fashion22", testList.get(1).getUsername());

        assertEquals(1, testList.get(2).getMonth());
        assertEquals("fashion22", testList.get(2).getUsername());

        testList.insertionSort(SinglyLinkedList.SORT_OPTIONS[0]);

        assertEquals(1, testList.get(0).getMonth());
        assertEquals("fashion22", testList.get(0).getUsername());

        assertEquals(1, testList.get(1).getMonth());
        assertEquals("aafootball", testList.get(1).getUsername());

        assertEquals(2, testList.get(2).getMonth());
        assertEquals("fashion22", testList.get(2).getUsername());
    }


    /**
     * Tests Add()
     */
    @Test
    public void testAdd()
    {
        assertEquals(0, testList2.size());
        DataPoint point1 = new DataPoint(
            1,
            "aafootball",
            "allaboutfootball",
            "ES",
            "Sports",
            22876452,
            333,
            4650272,
            518,
            170095);
        testList2.add(point1);
        assertEquals(1, testList2.size());

        boolean wasIllegalArgumentException = false;

        try
        {
            testList2.add(null);
        }
        catch (IllegalArgumentException exception69)
        {
            wasIllegalArgumentException = true;
            assertTrue(wasIllegalArgumentException);
        }

    }


    /**
     * Tests Add()
     */
    @Test
    public void testAdd2()
    {
        DataPoint point1 = new DataPoint(
            1,
            "aafootball",
            "allaboutfootball",
            "ES",
            "Sports",
            22876452,
            333,
            4650272,
            518,
            170095);

        DataPoint point2 = new DataPoint(
            2,
            "otherafootball",
            "notaboutfootball",
            "ES",
            "Sports",
            2243,
            33543,
            450272,
            5183,
            1095);

        testList2.add(point1);
        assertEquals(1, testList2.size());
        assertEquals(point1, testList2.get(0));

        testList2.add(0, point2);
        assertEquals(2, testList2.size());
        assertEquals(point2, testList2.get(0));

        boolean wasIllegalArgumentException = false;

        try
        {
            testList2.add(1, null);
        }
        catch (IllegalArgumentException exception70)
        {
            wasIllegalArgumentException = true;
            assertTrue(wasIllegalArgumentException);
        }

        boolean wasIndexOutOfBoundsException = false;

        try
        {
            testList2.add(-1, point2);
        }
        catch (IndexOutOfBoundsException exception71)
        {
            wasIndexOutOfBoundsException = true;
            assertTrue(wasIndexOutOfBoundsException);
        }

        boolean wasIndexOutOfBoundsException2 = false;

        try
        {
            testList2.add(9000, point2);
        }
        catch (IndexOutOfBoundsException exception71)
        {
            wasIndexOutOfBoundsException2 = true;
            assertTrue(wasIndexOutOfBoundsException2);
        }

        testList2.add(1, point2);

    }


    /**
     * Tests Clear()
     */
    @Test
    public void testClear()
    {

        DataPoint point1 = new DataPoint(
            1,
            "aafootball",
            "allaboutfootball",
            "ES",
            "Sports",
            22876452,
            333,
            4650272,
            518,
            170095);

        DataPoint point2 = new DataPoint(
            2,
            "otherafootball",
            "notaboutfootball",
            "ES",
            "Sports",
            2243,
            33543,
            450272,
            5183,
            1095);

        testList2.add(point1);
        testList2.add(point2);
        assertEquals(2, testList2.size());
        testList2.clear();
        assertEquals(0, testList2.size());
    }


    /**
     * Tests Contains()
     */
    @Test
    public void testContains()
    {
        DataPoint point1 = new DataPoint(
            1,
            "aafootball",
            "allaboutfootball",
            "ES",
            "Sports",
            22876452,
            333,
            4650272,
            518,
            170095);

        DataPoint point2 = new DataPoint(
            2,
            "otherafootball",
            "notaboutfootball",
            "ES",
            "Sports",
            2243,
            33543,
            450272,
            5183,
            1095);

        testList2.add(point1);
        // testList2.add(point2);
        assertEquals(1, testList2.size());

        assertTrue(testList2.contains(point1));
        assertFalse(testList2.contains(point2));
    }


    /**
     * Tests Equals()
     */
    @Test
    public void testEquals()
    {
        SinglyLinkedList<DataPoint> testList3 =
            new SinglyLinkedList<DataPoint>();

        DataPoint point1 = new DataPoint(
            1,
            "aafootball",
            "allaboutfootball",
            "ES",
            "Sports",
            22876452,
            333,
            4650272,
            518,
            170095);

        DataPoint point2 = new DataPoint(
            2,
            "otherafootball",
            "notaboutfootball",
            "ES",
            "Sports",
            2243,
            33543,
            450272,
            5183,
            1095);

        testList2.add(point1);
        testList2.add(point1);

        testList3.add(point1);
        testList3.add(point1);
        assertFalse(testList2.equals(testList));
        assertFalse(testList2.equals(null));
        assertTrue(testList.equals(testList));

        assertTrue(testList2.equals(testList3));

    }


    /**
     * Tests IsEmpty()
     */
    @Test
    public void testIsEmpty()
    {
        DataPoint point1 = new DataPoint(
            1,
            "aafootball",
            "allaboutfootball",
            "ES",
            "Sports",
            22876452,
            333,
            4650272,
            518,
            170095);

        DataPoint point2 = new DataPoint(
            2,
            "otherafootball",
            "notaboutfootball",
            "ES",
            "Sports",
            2243,
            33543,
            450272,
            5183,
            1095);
        assertTrue(testList2.isEmpty());
        testList2.add(point1);
        testList2.add(point1);

        assertEquals(2, testList2.size());
        assertFalse(testList2.isEmpty());
        testList2.clear();
        assertTrue(testList2.isEmpty());
    }


    /**
     * Tests Remove()
     */
    @Test
    public void testRemove()
    {
        boolean wasIndexOutOfBoundsException5 = false;

        try
        {
            testList.remove(-1);
        }
        catch (IndexOutOfBoundsException exception72)
        {
            wasIndexOutOfBoundsException5 = true;
            assertTrue(wasIndexOutOfBoundsException5);
        }

        DataPoint point1 = new DataPoint(
            1,
            "aafootball",
            "allaboutfootball",
            "ES",
            "Sports",
            22876452,
            333,
            4650272,
            518,
            170095);

        DataPoint point2 = new DataPoint(
            2,
            "otherafootball",
            "notaboutfootball",
            "ES",
            "Sports",
            2243,
            33543,
            450272,
            5183,
            1095);

        testList2.add(point1);
        testList2.add(point2);

        assertEquals(2, testList2.size());
        assertEquals(point1, testList2.get(0));
        testList2.remove(0);
        assertEquals(1, testList2.size());
        assertEquals(point2, testList2.get(0));
        testList2.remove(0);
        testList2.add(point1);
        testList2.add(point1);
        testList2.remove(1);

        boolean wasIndexOutOfBoundsException = false;

        try
        {
            testList.remove(-1);
        }
        catch (IndexOutOfBoundsException exception72)
        {
            wasIndexOutOfBoundsException = true;
            assertTrue(wasIndexOutOfBoundsException);
        }

    }


    /**
     * Tests Remove()
     */
    @Test
    public void testRemove2()
    {
        DataPoint point1 = new DataPoint(
            1,
            "aafootball",
            "allaboutfootball",
            "ES",
            "Sports",
            22876452,
            333,
            4650272,
            518,
            170095);

        DataPoint point2 = new DataPoint(
            2,
            "otherafootball",
            "notaboutfootball",
            "ES",
            "Sports",
            2243,
            33543,
            450272,
            5183,
            1095);

        testList2.add(point1);
        testList2.add(point2);
        testList2.add(point2);
        testList2.add(point2);

        assertEquals(4, testList2.size());
        assertEquals(point1, testList2.get(0));
        testList2.remove(point1);
        assertEquals(3, testList2.size());
        assertEquals(point2, testList2.get(0));

        boolean wasIndexOutOfBoundsException = false;

        try
        {
            testList.get(9000);
        }
        catch (IndexOutOfBoundsException exception73)
        {
            wasIndexOutOfBoundsException = true;
            assertTrue(wasIndexOutOfBoundsException);
        }

        testList2.remove(point2);
        testList2.remove(point2);
        testList2.remove(point2);
        testList2.remove(point1);

        testList2.remove(point2);

    }

}

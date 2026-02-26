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
 * Tests the MonthComparator
 * 
 */
public class MonthComparatorTest
    extends TestCase
{

    private MonthComparator monthComparer;

    // ----------------------------------------------------------
    /**
     * Sets up the MonthComparator test class
     */
    public void setUp()
    {
        monthComparer = new MonthComparator();
    }


    // ----------------------------------------------------------
    /**
     * Tests the compare method of MonthComparator
     */
    public void testCompare()
    {
        DataPoint left = new DataPoint(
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

        DataPoint right = new DataPoint(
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

        assertEquals(-1, monthComparer.compare(left, right));
    }
}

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
 * Tests the ReachEngagementComparator class.
 * 
 */
public class ReachEngagementComparatorTest
    extends TestCase
{

    private ReachEngagementComparator reachEngagementComparer;

    // ----------------------------------------------------------
    /**
     * Setup method for ReachEngagementComparatorTest.
     */
    public void setUp()
    {
        reachEngagementComparer = new ReachEngagementComparator();
    }


    // ----------------------------------------------------------
    /**
     * Tests the compare method of ReachEngagementComparator.
     */
    public void testCompare()
    {
        InfluencerEngagementRate left =
            new InfluencerEngagementRate("aafootball");
        left.addFollowers(23);
        left.addComments(1351);
        left.addViews(1541);
        left.addLikes(154615);
        left.setEngagementTraditional();
        left.setEngagementReach();

        InfluencerEngagementRate right =
            new InfluencerEngagementRate("fitnessandfashion");
        right.addFollowers(2453);
        right.addComments(324);
        right.addViews(2745);
        right.addLikes(1285);
        right.setEngagementTraditional();
        right.setEngagementReach();

        assertEquals(1, reachEngagementComparer.compare(left, right));
    }
}

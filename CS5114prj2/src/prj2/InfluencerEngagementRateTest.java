// Virginia Tech Honor Code Pledge:
//
// As a Hokie, I will conduct myself with honor and integrity at all times.
// I will not lie, cheat, or steal, nor will I accept the actions of those who
// do.
// -- Joseph Amaya: 905425401

package prj2;


import static org.junit.Assert.*;
import org.junit.Test;

// -------------------------------------------------------------------------
/**
 * Test class for InfluencerEngagementRate.
 * 
 */
public class InfluencerEngagementRateTest
{
    private InfluencerEngagementRate iER;

    // ----------------------------------------------------------
    /**
     * Sets up the InfluencerEngagementRate test class.
     */
    public void setUp()
    {
        iER = new InfluencerEngagementRate("foo");
    }


    // ----------------------------------------------------------
    /**
     * Tests the setEngagementTraditional method of InfluencerEngagementRate.
     */
    @Test
    public void testSetEngagementTraditional()
    {
        iER.setEngagementTraditional();
        assertEquals(iER.getEngagementTraditional(), 0.0, 0.01);
    }


    // ----------------------------------------------------------
    /**
     * Tests the setEngagementReach method of InfluencerEngagementRate.
     */
    @Test
    public void testSetEngagementReach()
    {
        iER.setEngagementReach();
        assertEquals(iER.getEngagementReach(), 0.0, 0.01);
    }


    // ----------------------------------------------------------
    /**
     * Tests the toStringTraditionalEngagement method of
     * InfluencerEngagementRate.
     */
    @Test
    public void testToStringTraditionalEngagement()
    {
        String out = iER.toStringTraditionalEngagement();
        assertTrue(out.equals("foo\n" + "traditional: na\n" + "=========="));
        iER.addFollowers(10);
        iER.addComments(100);
        iER.setEngagementTraditional();
        out = iER.toStringTraditionalEngagement();
        assertTrue(
            out.equals("foo\n" + "traditional: 1000.0\n" + "=========="));
    }


    // ----------------------------------------------------------
    /**
     * Tests the toStringReachEngagement method of InfluencerEngagementRate.
     */
    @Test
    public void testToStringReachEngagement()
    {
        String out = iER.toStringReachEngagement();
        assertTrue(out.equals("foo\n" + "reach: na\n" + "=========="));
        iER.addViews(10);
        iER.addComments(100);
        iER.setEngagementReach();
        out = iER.toStringReachEngagement();
        assertTrue(out.equals("foo\n" + "reach: 1000.0\n" + "=========="));
    }
}

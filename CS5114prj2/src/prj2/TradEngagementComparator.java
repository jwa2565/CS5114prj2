// Virginia Tech Honor Code Pledge:
//
// As a Hokie, I will conduct myself with honor and integrity at all times.
// I will not lie, cheat, or steal, nor will I accept the actions of those who
// do.
// -- Joseph Amaya: 905425401

package prj2;

import java.util.Comparator;

// -------------------------------------------------------------------------
/**
 * Aids in sorting InfluencerEngagementRates by traditional engagement
 */
public class TradEngagementComparator
    implements Comparator<InfluencerEngagementRate>
{
    // ----------------------------------------------------------
    /**
     * Compares two influencer engagement rates
     * 
     * @param right
     *            the InfluencerEngagement rate
     * @param left
     *            the InfluencerEngagegment rate
     * @return Returns the comparison result
     */
    public
        int
        compare(InfluencerEngagementRate left, InfluencerEngagementRate right)
    {
        Double leftDouble = left.getEngagementTraditional();
        Double rightDouble = right.getEngagementTraditional();
        return leftDouble.compareTo(rightDouble);
    }
}

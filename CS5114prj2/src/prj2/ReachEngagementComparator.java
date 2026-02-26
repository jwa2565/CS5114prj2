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
 * Aids in sorting InfluencerEngagementRate by reach engagement.
 * 
 */
public class ReachEngagementComparator
    implements Comparator<InfluencerEngagementRate>
{
    // ~ Fields ................................................................

    // ~ Constructors ..........................................................

    // ~Public Methods ........................................................

    @Override
    public
        int
        compare(InfluencerEngagementRate left, InfluencerEngagementRate right)
    {
        Double leftDouble = left.getEngagementReach();
        Double rightDouble = right.getEngagementReach();
        return leftDouble.compareTo(rightDouble);
    }
}

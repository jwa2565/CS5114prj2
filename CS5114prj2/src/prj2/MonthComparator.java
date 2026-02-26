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
 * Class used for sorting InfluencerEngagementRates by monthss
 * 
 */
public class MonthComparator
    implements Comparator<DataPoint>
{

    @Override
    public int compare(DataPoint left, DataPoint right)
    {
        return left.getMonth() - right.getMonth();
    }
}

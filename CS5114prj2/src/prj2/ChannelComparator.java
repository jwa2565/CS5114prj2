// Virginia Tech Honor Code Pledge:
//
// As a Hokie, I will conduct myself with honor and integrity at all times.
// I will not lie, cheat, or steal, nor will I accept the actions of those who
// do.
// -- Joseph Amaya: 905425401

package prj2;

import java.util.Comparator;

//-------------------------------------------------------------------------
/**
* The comparator used for sorting InfluencerEngagements by channel name.
* 
*/
public class ChannelComparator
 implements Comparator<InfluencerEngagementRate>
{

 @Override
 public
     int
     compare(InfluencerEngagementRate left, InfluencerEngagementRate right)
 {
     // String output = left.getChannelName() + ", " + right.getChannelName()
     // + ": " + (left.getChannelName().compareTo(right.getChannelName()));
     // System.out.println(output);

     String leftString = left.getChannelName().toLowerCase();
     String rightString = right.getChannelName().toLowerCase();

     // return left.getChannelName().compareTo(right.getChannelName());
     return leftString.compareTo(rightString);
 }
}

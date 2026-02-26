// Virginia Tech Honor Code Pledge:
//
// As a Hokie, I will conduct myself with honor and integrity at all times.
// I will not lie, cheat, or steal, nor will I accept the actions of those who
// do.
// -- Joseph Amaya: 905425401

package prj2;

import prj2.*;

//-------------------------------------------------------------------------
/**
* The main back-end class used for managing all back-end responsibilities
* 
*/
public class Project2Calculator
{
 // ~ Fields ................................................................

 private int[] range;
 private SinglyLinkedList<InfluencerEngagementRate> influencerEngagement;

 // ~ Constructors ..........................................................
 // assuming range array is from lowest month to highest month, contiguous.
 // what if range is out of range, like month 16 or something
 // what if no data?

 // ----------------------------------------------------------
 /**
  * Create a new Project2Calculator object.
  * 
  * @param data
  *            SinglyLinkedList of datapoints from the input parsing
  */
 public Project2Calculator(SinglyLinkedList<DataPoint> data)
 {
     this(data, new int[] { 0, 1, 2 });
 }


 // ----------------------------------------------------------
 /**
  * Create a new Project2Calculator object.
  * 
  * @param data
  *            SinglyLinkedList of datapoints from the input parsing
  * @param range
  *            The month range
  */
 public Project2Calculator(SinglyLinkedList<DataPoint> data, int[] range)
 {
     this.range = range;
     influencerEngagement = new SinglyLinkedList<InfluencerEngagementRate>();

     data.insertionSort(SinglyLinkedList.SORT_OPTIONS[0]);

     int index = getFirstMonthIndex(data);
     boolean inRange = false;

     if (index != -1) // does nothing if range is not valid
     {
         inRange = true;

         while (inRange)
         {
             addData(data.get(index));
             index++;

             // assuming last entry in array is largest
             if (index >= data.size())
             {
                 inRange = false;
             }
             else if ((data.get(index).getMonth() > range[range.length - 1]))
             {
                 inRange = false;
             }

         }

         setEngagement();
     }

 }
 // ~Public Methods ........................................................


 private int getFirstMonthIndex(SinglyLinkedList<DataPoint> data)
 {
     int index = -1;
     for (int i = 0; i < data.size(); i++)
     {
         if (data.get(i).getMonth() == range[0])
         {
             index = i;
             return index;
         }
     }
     return index;
 }


 private void addData(DataPoint data)
 {

     int index = userIndex(data.getChannelName());

     if (index > -1) // means user is already in linkedList
     {
         influencerEngagement.get(index).addComments(data.getComments());
         influencerEngagement.get(index).addLikes(data.getLikes());
         influencerEngagement.get(index).addFollowers(data.getFollowers());
         influencerEngagement.get(index).addViews(data.getViews());

     }

     else // means new user
     {
         InfluencerEngagementRate newInfluencer =
             new InfluencerEngagementRate(
                 data.getChannelName(),
                 data.getComments(),
                 data.getLikes(),
                 data.getFollowers(),
                 data.getViews());

         influencerEngagement.add(newInfluencer);

     }

 }


 private int userIndex(String channelName)
 {
     int userIndex = -1;

     for (int i = 0; i < influencerEngagement.size(); i++)
     {
         if (influencerEngagement.get(i).getChannelName()
             .equals(channelName))
         {
             userIndex = i;
             return userIndex;

         }
     }

     return userIndex;

 }


 private void setEngagement()
 {
     for (int i = 0; i < influencerEngagement.size(); i++)
     {
         influencerEngagement.get(i).setEngagementTraditional();
         influencerEngagement.get(i).setEngagementReach();
     }
 }


 // ----------------------------------------------------------
 /**
  * Gets the influencer engagement rate
  * 
  * @return Returns the influencer engagement rate
  */
 public SinglyLinkedList<InfluencerEngagementRate> getInfluencerEngagement()
 {
     return influencerEngagement;
 }


 // ----------------------------------------------------------
 /**
  * Returns string representation of all engagement rates
  * 
  * @return Returns string representation of all engagement rates
  */
 public String toString()
 {
     String output = "";

     influencerEngagement.insertionSort(SinglyLinkedList.SORT_OPTIONS[1]);
     // sort by channel name

     for (int i = 0; i < influencerEngagement.size(); i++)
     {
         output = output
             + influencerEngagement.get(i).toStringTraditionalEngagement()
             + "\n";
     }

     output = output + "**********" + "\n**********\n";

     influencerEngagement.insertionSort(SinglyLinkedList.SORT_OPTIONS[3]);
     // sort by engagement reach

     for (int i = influencerEngagement.size() - 1; i >= 0; i--)
     {
         output =
             output + influencerEngagement.get(i).toStringReachEngagement();

         if (i != 0)
         {
             output = output + "\n";
         }
     }

     return output;
 }

}

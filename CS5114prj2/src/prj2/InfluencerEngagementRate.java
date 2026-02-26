// Virginia Tech Honor Code Pledge:
//
// As a Hokie, I will conduct myself with honor and integrity at all times.
// I will not lie, cheat, or steal, nor will I accept the actions of those who
// do.
// -- Joseph Amaya: 905425401

package prj2;


//-------------------------------------------------------------------------
/**
* For calculating and storing influencer engagement rates
* 
*/
public class InfluencerEngagementRate
{
 // ~ Fields ................................................................

 private String channelName;
 private double engagementTraditional;
 private double engagementReach;
 private int comments;
 private int likes;
 private int followerCount;
 private int views;
 // ~ Constructors ..........................................................

 // ----------------------------------------------------------
 /**
  * Create a new InfluencerEngagementRate object.
  * 
  * @param channelName
  *            the channel name of the influencer
  */
 public InfluencerEngagementRate(String channelName)
 {
     this.channelName = channelName;
     engagementTraditional = 0.0;
     engagementReach = 0.0;
     comments = 0;
     likes = 0;
     followerCount = 0;
     views = 0;
 }


 // ----------------------------------------------------------
 /**
  * Create a new InfluencerEngagementRate object.
  * 
  * @param channelName
  *            The channel name of the influencer
  * @param comments
  *            The number of comments for the influencer
  * @param likes
  *            The number of likes for the influencer
  * @param followerCount
  *            The number of followers for the influencer
  * @param views
  *            The number of views for the influencer
  */
 public InfluencerEngagementRate(
     String channelName,
     int comments,
     int likes,
     int followerCount,
     int views)
 {
     this.channelName = channelName;
     this.comments = comments;
     this.likes = likes;
     this.followerCount = followerCount;
     this.views = views;

 }


 // ~Public Methods ........................................................
 // ----------------------------------------------------------
 /**
  * Adds n comments to the comment count.
  * 
  * @param inComments
  *            The new comment count to add.
  */
 public void addComments(int inComments)
 {
     comments = comments + inComments;
 }


 // ----------------------------------------------------------
 // ----------------------------------------------------------
 /**
  * Gets the comment count
  * 
  * @return Returns the comment count
  */
 public int getComments()
 {
     return comments;
 }


 // ----------------------------------------------------------
 /**
  * Adds a new number of likes to the total likes count
  * 
  * @param inLikes
  *            The number of likes to add
  */
 public void addLikes(int inLikes)
 {
     likes = likes + inLikes;
 }


 // ----------------------------------------------------------
 /**
  * Gets the total number of likes
  * 
  * @return Returns the total number of likes
  */
 public int getLikes()
 {
     return likes;
 }


 // ----------------------------------------------------------
 /**
  * Gets the total number of followers
  * 
  * @param inFollowers
  *            The number of followers to add
  */
 public void addFollowers(int inFollowers)
 {
     // followerCount = followerCount + inFollowers;
     followerCount = inFollowers;
     // this SHOULD fix the traditional engagement rate calculation. The
     // month range should already be sorted, so the last inFollowers should
     // correspond to the last month of the range
 }


 // ----------------------------------------------------------
 /**
  * Gets the total number of followers
  * 
  * @return Returns the total number of followers
  */
 public int getFollowers()
 {
     return followerCount;
 }


 // ----------------------------------------------------------
 /**
  * Adds inViews views to the current view count
  * 
  * @param inViews
  *            The number of views to add
  */
 public void addViews(int inViews)
 {
     views = views + inViews;
 }


 // ----------------------------------------------------------
 /**
  * Gets the current number of views
  * 
  * @return Returns the current number of views
  */
 public int getViews()
 {
     return views;
 }


 // ----------------------------------------------------------
 /**
  * Gets the InfluencerEngagementRate's traditional engagement rate
  * 
  * @return Returns the InfluencerEngagementRate's traditional eng rate
  */
 public double getEngagementTraditional()
 {

     return engagementTraditional;
 }


 // ----------------------------------------------------------
 /**
  * Sets the traditional engagement rate
  */
 public void setEngagementTraditional()
 {
     if (followerCount == 0)
     {
         engagementTraditional = 0.0;
     }

     else
     {
         engagementTraditional =
             (((comments + likes) * 1.0) / followerCount) * 100.0;
     }

 }


 // ----------------------------------------------------------
 /**
  * Gets the reach engagement rate
  * 
  * @return Returns the reach engagement rate
  */
 public double getEngagementReach()
 {
     return engagementReach;
 }


 // ----------------------------------------------------------
 /**
  * Sets the reach engagement rate
  */
 public void setEngagementReach()
 {
     if (views == 0)
     {
         engagementReach = 0.0;
     }

     else
     {
         engagementReach = (((comments + likes) * 1.0) / views) * 100.0;
     }

 }


 // ----------------------------------------------------------
 /**
  * Gets the channel name
  * 
  * @return Returns the channel name
  */
 public String getChannelName()
 {
     return channelName;
 }


 // ----------------------------------------------------------
 /**
  * Converts the traditional engagement rate to a string
  * 
  * @return Returns a string representation of the trad engagement rate
  */
 public String toStringTraditionalEngagement()
 {
     String output = "";

     output = output + channelName + "\n";
     if (engagementTraditional != 0.0)
     {
         output = output + "traditional: "
             + String.format("%.1f", engagementTraditional) + "\n";
     }

     else
     {
         output = output + "traditional: na\n";
     }

     output = output + "==========";

     return output;
 }


 // ----------------------------------------------------------
 /**
  * Converts the reach engagement rate to a string
  * 
  * @return Returns a string representation of the reach engagement rate
  */
 public String toStringReachEngagement()
 {
     String output = "";

     output = output + channelName + "\n";

     if (engagementReach != 0.0)
     {
         output = output + "reach: " + String.format("%.1f", engagementReach)
             + "\n";
     }

     else
     {
         output = output + "reach: na\n";
     }

     output = output + "==========";

     return output;
 }

}

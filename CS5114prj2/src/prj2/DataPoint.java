// Virginia Tech Honor Code Pledge:
//
// As a Hokie, I will conduct myself with honor and integrity at all times.
// I will not lie, cheat, or steal, nor will I accept the actions of those who
// do.
// -- Joseph Amaya: 905425401

package prj2;

//-------------------------------------------------------------------------
/**
* Intermediary storage class for reading file input and converting to
* InfluencerEngagement
* 
*/
public class DataPoint
{
 // ~ Fields ................................................................
 /**
  * Static list for storing the months to their corresponding index in an
  * array
  */
 public static final String[] MONTHS =
     { "January", "February", "March", "April", "May", "June", "July",
         "August", "September", "October", "November", "December" };

 private int month;
 private String username;
 private String channelName;
 private String country;
 private String mainTopic;
 private int likes;
 private int posts;
 private int followers;
 private int comments;
 private int views;

 // ~ Constructors ..........................................................
 // ----------------------------------------------------------
 /**
  * Create a new DataPoint object.
  * 
  * @param m
  *            Month
  * @param u
  *            Username
  * @param cN
  *            Channel name
  * @param c
  *            Country
  * @param mT
  *            Main topic
  * @param l
  *            Likes
  * @param p
  *            Posts
  * @param f
  *            Followers
  * @param co
  *            Comments
  * @param v
  *            Views
  */
 public DataPoint(
     int m,
     String u,
     String cN,
     String c,
     String mT,
     int l,
     int p,
     int f,
     int co,
     int v)
 {
     setMonth(m);
     setUsername(u);
     setChannelName(cN);
     setCountry(c);
     setMainTopic(mT);
     setLikes(l);
     setPosts(p);
     setFollowers(f);
     setComments(co);
     setViews(v);
 }


 // ----------------------------------------------------------
 /**
  * Get the current value of month.
  * 
  * @return The value of month for this object.
  */
 public int getMonth()
 {
     return month;
 }


 // ----------------------------------------------------------
 /**
  * Set the value of month for this object.
  * 
  * @param month
  *            The new value for month.
  */
 public void setMonth(int month)
 {
     this.month = month;
 }


 // ----------------------------------------------------------
 /**
  * Get the current value of username.
  * 
  * @return The value of username for this object.
  */
 public String getUsername()
 {
     return username;
 }


 // ----------------------------------------------------------
 /**
  * Set the value of username for this object.
  * 
  * @param username
  *            The new value for username.
  */
 public void setUsername(String username)
 {
     this.username = username;
 }


 // ----------------------------------------------------------
 /**
  * Get the current value of channelName.
  * 
  * @return The value of channelName for this object.
  */
 public String getChannelName()
 {
     return channelName;
 }


 // ----------------------------------------------------------
 /**
  * Set the value of channelName for this object.
  * 
  * @param channelName
  *            The new value for channelName.
  */
 public void setChannelName(String channelName)
 {
     this.channelName = channelName;
 }


 // ----------------------------------------------------------
 /**
  * Get the current value of country.
  * 
  * @return The value of country for this object.
  */
 public String getCountry()
 {
     return country;
 }


 // ----------------------------------------------------------
 /**
  * Set the value of country for this object.
  * 
  * @param country
  *            The new value for country.
  */
 public void setCountry(String country)
 {
     this.country = country;
 }


 // ----------------------------------------------------------
 /**
  * Get the current value of mainTopic.
  * 
  * @return The value of mainTopic for this object.
  */
 public String getMainTopic()
 {
     return mainTopic;
 }


 // ----------------------------------------------------------
 /**
  * Set the value of mainTopic for this object.
  * 
  * @param mainTopic
  *            The new value for mainTopic.
  */
 public void setMainTopic(String mainTopic)
 {
     this.mainTopic = mainTopic;
 }


 // ----------------------------------------------------------
 /**
  * Get the current value of likes.
  * 
  * @return The value of likes for this object.
  */
 public int getLikes()
 {
     return likes;
 }


 // ----------------------------------------------------------
 /**
  * Set the value of likes for this object.
  * 
  * @param likes
  *            The new value for likes.
  */
 public void setLikes(int likes)
 {
     this.likes = likes;
 }


 // ----------------------------------------------------------
 /**
  * Get the current value of posts.
  * 
  * @return The value of posts for this object.
  */
 public int getPosts()
 {
     return posts;
 }


 // ----------------------------------------------------------
 /**
  * Set the value of posts for this object.
  * 
  * @param posts
  *            The new value for posts.
  */
 public void setPosts(int posts)
 {
     this.posts = posts;
 }


 // ----------------------------------------------------------
 /**
  * Get the current value of followers.
  * 
  * @return The value of followers for this object.
  */
 public int getFollowers()
 {
     return followers;
 }


 // ----------------------------------------------------------
 /**
  * Set the value of followers for this object.
  * 
  * @param followers
  *            The new value for followers.
  */
 public void setFollowers(int followers)
 {
     this.followers = followers;
 }


 // ----------------------------------------------------------
 /**
  * Get the current value of comments.
  * 
  * @return The value of comments for this object.
  */
 public int getComments()
 {
     return comments;
 }


 // ----------------------------------------------------------
 /**
  * Set the value of comments for this object.
  * 
  * @param comments
  *            The new value for comments.
  */
 public void setComments(int comments)
 {
     this.comments = comments;
 }


 // ----------------------------------------------------------
 /**
  * Get the current value of views.
  * 
  * @return The value of views for this object.
  */
 public int getViews()
 {
     return views;
 }


 // ----------------------------------------------------------
 /**
  * Set the value of views for this object.
  * 
  * @param views
  *            The new value for views.
  */
 public void setViews(int views)
 {
     this.views = views;
 }
}

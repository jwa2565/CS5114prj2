package prj2;

//Virginia Tech Honor Code Pledge:
//
//As a Hokie, I will conduct myself with honor and integrity at all times.
//I will not lie, cheat, or steal, nor will I accept the actions of those who
//do.
//-- Joseph Amaya: 905425401

import java.awt.*;
import java.text.DecimalFormat;
import cs2.Window;
import cs2.Button;
import cs2.Shape;
import cs2.TextShape;
import cs2.*;

/**
* Class used for reading file input and parsing/ processing them
* 
*/
public class GUI_VisualWindow
{
 // ~ Fields ................................................................
 private Window window;
 private Project5Calculator calculator;
 private SinglyLinkedList<DataPoint> originalData;
 private SinglyLinkedList<InfluencerEngagementRate> data;
 private static final String PATTERN = "#.#";
 private DecimalFormat df;

 private static final int BAR_WIDTH = 40;
 private static final int BAR_SPACING = 90;
 private static final int MAX_BAR_HEIGHT = 200;
 private static final int BASELINE_Y = 400;

 private boolean useTraditional = true;
 private boolean sortByName = true;
 private int[] currentMonthRange = { 0, 1, 2 };

 // ~ Constructors ..........................................................
 /**
  * Constructor
  * 
  * @param calculator
  *            the Project2Calculator for initial data
  * @param originalData
  *            the original parsed DataPoint list
  */
 public GUI_VisualWindow(
     Project2Calculator calculator,
     SinglyLinkedList<DataPoint> originalData)
 {
     this.calculator = calculator;
     this.originalData = originalData;
     this.data = calculator.getInfluencerEngagement();
     this.df = new DecimalFormat(PATTERN);

     this.window = new Window();
     this.window.setTitle("Project 5 - jacobelder, jwa2565, iankoide");
     this.window.setSize(1000, 600);

     setUpButtons();
     drawChart();
 }


 // ~Public Methods ........................................................
 /**
  * method to set up the buttons inside of the GUI
  */
 private void setUpButtons()
 {
     Button sortChannel = new Button("Sort by Channel Name");
     sortChannel.onClick(this, "clickSortChannel");
     window.addButton(sortChannel, WindowSide.NORTH);

     Button sortEngagement = new Button("Sort by Engagement Rate");
     sortEngagement.onClick(this, "clickSortEngagement");
     window.addButton(sortEngagement, WindowSide.NORTH);

     Button sortTraditional = new Button("Traditional Engagement Rate");
     sortTraditional.onClick(this, "clickTraditionalEngagement");
     window.addButton(sortTraditional, WindowSide.WEST);

     Button sortReach = new Button("Reach Engagement Rate");
     sortReach.onClick(this, "clickReachEngagement");
     window.addButton(sortReach, WindowSide.WEST);

     Button sortJanuary = new Button("January");
     sortJanuary.onClick(this, "clickSortJanuary");
     window.addButton(sortJanuary, WindowSide.SOUTH);

     Button sortFebruary = new Button("February");
     sortFebruary.onClick(this, "clickSortFebruary");
     window.addButton(sortFebruary, WindowSide.SOUTH);

     Button sortMarch = new Button("March");
     sortMarch.onClick(this, "clickSortMarch");
     window.addButton(sortMarch, WindowSide.SOUTH);

     Button firstQuarter = new Button("First Quarter (Jan - March)");
     firstQuarter.onClick(this, "clickFirstQuarter");
     window.addButton(firstQuarter, WindowSide.SOUTH);

     Button quit = new Button("Quit");
     quit.onClick(this, "clickQuit");
     window.addButton(quit, WindowSide.NORTH);
 }


 /**
  * Clicked the quit button
  * 
  * @param b
  *            the button clicked
  */
 public void clickQuit(Button b)
 {
     System.exit(0);
 }


 /**
  * Clicked the sort channel button
  * 
  * @param b
  *            the button clicked
  */
 public void clickSortChannel(Button b)
 {
     sortByName = true;
     drawChart();
 }


 /**
  * Clicked the sort engagement rate button
  * 
  * @param b
  *            the button clicked
  */
 public void clickSortEngagement(Button b)
 {
     sortByName = false;
     drawChart();
 }


 /**
  * Clicked the sort by reach engagement rate button
  * 
  * @param b
  *            the button clicked
  */
 public void clickReachEngagement(Button b)
 {
     useTraditional = false;
     drawChart();
 }


 /**
  * Clicked the sort by traditional engagement rate button
  * 
  * @param b
  *            the button clicked
  */
 public void clickTraditionalEngagement(Button b)
 {
     useTraditional = true;
     drawChart();
 }


 /**
  * Clicked the sort January button
  * 
  * @param b
  *            the button clicked
  */
 public void clickSortJanuary(Button b)
 {
     currentMonthRange = new int[] { 0 };
     calculator = new Project2Calculator(originalData, currentMonthRange);
     data = calculator.getInfluencerEngagement();
     drawChart();
 }


 /**
  * Clicked the sort February button
  * 
  * @param b
  *            the button clicked
  */
 public void clickSortFebruary(Button b)
 {
     currentMonthRange = new int[] { 1 };
     calculator = new Project2Calculator(originalData, currentMonthRange);
     data = calculator.getInfluencerEngagement();
     drawChart();
 }


 /**
  * Clicked the sort March button
  * 
  * @param b
  *            the button clicked
  */
 public void clickSortMarch(Button b)
 {
     currentMonthRange = new int[] { 2 };
     calculator = new Project2Calculator(originalData, currentMonthRange);
     data = calculator.getInfluencerEngagement();
     drawChart();
 }


 /**
  * Clicked the sort First Quarter button
  * 
  * @param b
  *            the button clicked
  */
 public void clickFirstQuarter(Button b)
 {
     currentMonthRange = new int[] { 0, 1, 2 };
     calculator = new Project2Calculator(originalData, currentMonthRange);
     data = calculator.getInfluencerEngagement();
     drawChart();
 }


 /**
  * Method to draw the chart
  */
 public void drawChart()
 {
     window.removeAllShapes();

     if (sortByName)
     {
         data.insertionSort(SinglyLinkedList.SORT_OPTIONS[1]);
     }
     else
     {
         if (useTraditional)
         {
             data.insertionSort(SinglyLinkedList.SORT_OPTIONS[2]);
         }
         else
         {
             data.insertionSort(SinglyLinkedList.SORT_OPTIONS[3]);
         }
     }

     TextShape header1 = new TextShape(20, 40, getEngagementTypeText());
     window.addShape(header1);
     TextShape header2 = new TextShape(20, 60, getSortTypeText());
     window.addShape(header2);

     String monthLabel = "Time Period: ";
     if (currentMonthRange.length == 1)
     {
         if (currentMonthRange[0] == 0)
         {
             monthLabel += "January";
         }
         else if (currentMonthRange[0] == 1)
         {
             monthLabel += "February";
         }
         else if (currentMonthRange[0] == 2)
         {
             monthLabel += "March";
         }
         else
         {
             monthLabel += "Unknown";
         }
     }
     else if (currentMonthRange.length == 3 && currentMonthRange[0] == 0
         && currentMonthRange[1] == 1 && currentMonthRange[2] == 2)
     {
         monthLabel += "First Quarter (Jan - March)";
     }
     else
     {
         monthLabel += "Unknown";
     }
     TextShape header3 = new TextShape(20, 20, monthLabel);
     window.addShape(header3);

     int start = 0;
     int end = data.size();
     int step = 1;
     if (!sortByName)
     {
         start = data.size() - 1;
         end = -1;
         step = -1;
     }

     int x = 80;
     Color[] colors = { Color.ORANGE, Color.BLUE, Color.GREEN, Color.MAGENTA,
         Color.CYAN };

     for (int i = start; i != end; i += step)
     {
         InfluencerEngagementRate rate = data.get(i);
         String channel = rate.getChannelName();
         double trad = rate.getEngagementTraditional();
         double reach = rate.getEngagementReach();
         double engagementVal = useTraditional ? trad : reach;

         if (engagementVal > 0)
         {
             String displayVal = df.format(engagementVal);
             int height = (int)(Math.max(
                 10,
                 Math.min(engagementVal, 1000) / 1000.0 * MAX_BAR_HEIGHT));

             int colorIndex = i % colors.length;
             Shape bar = new Shape(
                 x,
                 BASELINE_Y - height,
                 BAR_WIDTH,
                 height,
                 colors[colorIndex]);
             TextShape label = new TextShape(
                 x + BAR_WIDTH / 4 - 15,
                 BASELINE_Y + 5,
                 channel);
             TextShape valueShape = new TextShape(
                 x + BAR_WIDTH / 4 - 15,
                 BASELINE_Y + 25,
                 displayVal);

             window.addShape(bar);
             window.addShape(label);
             window.addShape(valueShape);
         }
         else
         {
             TextShape label = new TextShape(
                 x + BAR_WIDTH / 4 - 10,
                 BASELINE_Y + 5,
                 channel);
             TextShape valueShape = new TextShape(
                 x + BAR_WIDTH / 4 - 10,
                 BASELINE_Y + 25,
                 "N/A");

             window.addShape(label);
             window.addShape(valueShape);
         }

         x += BAR_WIDTH + BAR_SPACING;
     }
 }


 /**
  * string method for the sorting header
  * 
  * @return a String representation of the sort method
  */
 private String getSortTypeText()
 {
     return sortByName
         ? "Sorting by Channel Name"
         : "Sorting by Engagement Rate";
 }


 /**
  * string method for the sorting by engagement type header
  * 
  * @return a String representation of the sort method
  */
 private String getEngagementTypeText()
 {
     return useTraditional
         ? "Traditional Engagement Rate"
         : "Reach Engagement Rate";
 }
}

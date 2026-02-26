// Virginia Tech Honor Code Pledge:
//
// As a Hokie, I will conduct myself with honor and integrity at all times.
// I will not lie, cheat, or steal, nor will I accept the actions of those who
// do.
// -- Joseph Amaya: 905425401

package prj2;



//-------------------------------------------------------------------------
/**
* Write a one-sentence summary of your class here. Follow it with additional
* details about its purpose, what abstraction it represents, and how to use it.
* 
*/
public class ProjectRunner
{
 // ----------------------------------------------------------
 /**
  * Initializes and starts the main program
  * 
  * @param args
  *            List of args for the main project runner
  */
 public static void main(String[] args)
 {
     boolean showConsole = true;
     boolean showGUI = true;

     InputFileReader filer;
     if (args.length > 0)
     {
         filer = new InputFileReader(args[0]);
     }
     else
     {
         filer = new InputFileReader("SampleInput1_2023.csv");
     }

     SinglyLinkedList<DataPoint> data = filer.readFile();
     int[] range = { 0, 1, 2 };
     Project2Calculator calc = new Project2Calculator(data, range);

     if (showConsole)
     {
         System.out.println(calc.toString());
     }
     if (showGUI)
     {
         new GUI_VisualWindow(calc, data);
     }
 }
}

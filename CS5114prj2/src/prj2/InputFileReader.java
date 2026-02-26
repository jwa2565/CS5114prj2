// Virginia Tech Honor Code Pledge:
//
// As a Hokie, I will conduct myself with honor and integrity at all times.
// I will not lie, cheat, or steal, nor will I accept the actions of those who
// do.
// -- Joseph Amaya: 905425401

package prj2;


import java.util.Scanner;
import student.IOHelper;

// -------------------------------------------------------------------------
/**
 * Class used for reading file input and parsing/ processing them
 * 
 */
public class InputFileReader
{
    // ~ Fields ................................................................
    private String filename;

    // ~ Constructors ..........................................................
    // ----------------------------------------------------------
    /**
     * Create a new InputFileReader object.
     * 
     * @param filename
     *            The path to the file to read as input
     */
    public InputFileReader(String filename)
    {
        this.filename = filename;
    }


    // ~Public Methods ........................................................
    // ----------------------------------------------------------
    /**
     * Reads the file and parses it to convert to DataPoints for our
     * SinglyLinkedList
     */
    public SinglyLinkedList<DataPoint> readFile()
    {
        SinglyLinkedList<DataPoint> datapoints =
            new SinglyLinkedList<DataPoint>();

        Scanner inStream = IOHelper.createScanner(filename);
        inStream.nextLine();// skip header
        while (inStream.hasNextLine())
        {

            String line = inStream.nextLine().replaceAll(" ", "");
            String[] values = line.split(",");
            String month = values[0];
            String username = values[1];
            String channel = values[2];
            String country = values[3];
            String mainTopic = values[4];
            int likes = toInt(values[5]);
            int posts = toInt(values[6]);
            int followers = toInt(values[7]);
            int comments = toInt(values[8]);
            int views = toInt(values[9]);

            // Checking if the month is valid
            int index = -1;
            for (int i = 0; i < DataPoint.MONTHS.length; i++)
            {
                if (month.equals(DataPoint.MONTHS[i]))
                {
                    index = i;
                    break;
                }
            }

            if (index == -1)
            {
                // Throw an error?
                continue;
            }

            DataPoint datapoint = new DataPoint(
                index,
                username,
                channel,
                country,
                mainTopic,
                likes,
                posts,
                followers,
                comments,
                views);
            datapoints.add(datapoint);
        }

        return datapoints;
    }


    private int toInt(String str)
    {
        try
        {
            return Integer.parseInt(str);
        }
        catch (Exception e)
        {
            return 0;
        }
    }
}

// Virginia Tech Honor Code Pledge:
//
// As a Hokie, I will conduct myself with honor and integrity at all times.
// I will not lie, cheat, or steal, nor will I accept the actions of those who
// do.
// -- Joseph Amaya: 905425401

package prj2;


import student.TestCase;

// -------------------------------------------------------------------------
/**
 * Tests the Project2Calculator class.
 * 
 */
public class Project2CalculatorTest
    extends TestCase
{
    private Project2Calculator testingCalculator;

    private Project2Calculator testingCalculator2;

    /**
     * Setup() the test
     */
    public void setUp()
    {
        SinglyLinkedList<DataPoint> data = setupInitialData();
        SinglyLinkedList<DataPoint> data2 = setupInitialData2();
        int[] range = { 1, 2, 3 };

        testingCalculator = new Project2Calculator(data, range);

        testingCalculator2 = new Project2Calculator(data2, range);

        Project2Calculator testingCalculator3 = new Project2Calculator(data2);
        testingCalculator3.getInfluencerEngagement();
    }


    // ----------------------------------------------------------
    /**
     * Tests the getInfluencerEngagement method of Project2Calculator.
     */
    public void testingGetInfluencerEngagement()
    {
        SinglyLinkedList<InfluencerEngagementRate> testEngagementRate =
            testingCalculator.getInfluencerEngagement();

        int index = 3;

        assertEquals(
            "allaboutfootball",
            testEngagementRate.get(index).getChannelName());
        assertEquals(
            1525.30,
            testEngagementRate.get(index).getEngagementTraditional(),
            .02);
        assertEquals(1568, testEngagementRate.get(index).getComments());
        assertEquals(71768302, testEngagementRate.get(index).getLikes());
        assertEquals(4705300, testEngagementRate.get(index).getFollowers());
        assertEquals(510285, testEngagementRate.get(index).getViews());

        System.out.println(testEngagementRate.get(index).getChannelName());
        System.out.println(
            "Traditional: "
                + testEngagementRate.get(index).getEngagementTraditional());
        System.out.println(
            "Reach: " + testEngagementRate.get(index).getEngagementReach());
        System.out.println(
            "Comments: " + testEngagementRate.get(index).getComments());
        System.out
            .println("Likes: " + testEngagementRate.get(index).getLikes());
        System.out.println(
            "Followers: " + testEngagementRate.get(index).getFollowers());
        System.out
            .println("Views: " + testEngagementRate.get(index).getViews());

    }

    // ----------------------------------------------------------
    /**
     * Tests the sorting method of Project2Calculator.
     */
    /*
     * public void testingSorting() { SinglyLinkedList<InfluencerEngagementRate>
     * testEngagementRate = testingCalculator.getInfluencerEngagement();
     * testEngagementRate.insertionSort(SinglyLinkedList.SORT_OPTIONS[1]); int
     * index = 3; }
     */


    // ----------------------------------------------------------
    /**
     * Tests the toString method of Project2Calculator.
     */
    public void testingToString()
    {
        String expects = "ArtAllDay\r\n" + "traditional: 3362.6\r\n"
            + "==========\r\n" + "australian_wildlife\r\n"
            + "traditional: 34.6\r\n" + "==========\r\n" + "JustBeatz\r\n"
            + "traditional: 116.6\r\n" + "==========\r\n"
            + "wizardHighSchool\r\n" + "traditional: 106.2\r\n"
            + "==========\r\n" + "**********\r\n" + "**********\r\n"
            + "JustBeatz\r\n" + "reach: 11.9\r\n" + "==========\r\n"
            + "wizardHighSchool\r\n" + "reach: 6.9\r\n" + "==========\r\n"
            + "ArtAllDay\r\n" + "reach: 4.6\r\n" + "==========\r\n"
            + "australian_wildlife\r\n" + "reach: 3.5\r\n" + "==========";

        assertEquals(expects, testingCalculator2.toString());
        System.out.println(testingCalculator2.toString());
    }


    private SinglyLinkedList<DataPoint> setupInitialData()
    {
        SinglyLinkedList<DataPoint> data = new SinglyLinkedList<DataPoint>();

        DataPoint point1 = new DataPoint(
            1,
            "aafootball",
            "allaboutfootball",
            "ES",
            "Sports",
            22876452,
            333,
            4650272,
            518,
            170095);
        data.add(point1);

        DataPoint point2 = new DataPoint(
            1,
            "fashion22",
            "fitnessandfashion",
            "US",
            "Fashion",
            43048545,
            692,
            3566876,
            475,
            228755);
        data.add(point2);

        DataPoint point3 = new DataPoint(
            1,
            "mmario",
            "artiseverywhere",
            "US",
            "Art",
            4670492,
            88,
            3470330,
            470,
            117616);
        data.add(point3);

        DataPoint point4 = new DataPoint(
            1,
            "jade",
            "geektechlife",
            "US",
            "Tech",
            8442643,
            184,
            3345517,
            392,
            107240);
        data.add(point4);

        DataPoint point5 = new DataPoint(
            2,
            "aafootball",
            "allaboutfootball",
            "ES",
            "Sports",
            25402302,
            200,
            5000032,
            490,
            170095);
        data.add(point5);

        DataPoint point6 = new DataPoint(
            2,
            "fashion22",
            "fitnessandfashion",
            "US",
            "Fashion",
            46675666,
            457,
            3399000,
            522,
            228755);
        data.add(point6);

        DataPoint point7 = new DataPoint(
            2,
            "mmario",
            "artiseverywhere",
            "US",
            "Art",
            5200032,
            121,
            3200100,
            523,
            117616);
        data.add(point7);

        DataPoint point8 = new DataPoint(
            2,
            "jade",
            "geektechlife",
            "US",
            "Tech",
            9012234,
            205,
            3500002,
            420,
            107240);
        data.add(point8);

        DataPoint point9 = new DataPoint(
            3,
            "aafootball",
            "allaboutfootball",
            "ES",
            "Sports",
            23489548

            ,
            357,
            4705300,
            560,
            170095);
        data.add(point9);

        DataPoint point10 = new DataPoint(
            3,
            "fashion22",
            "fitnessandfashion",
            "US",
            "Fashion",
            45065987,
            557,
            3900201,
            480,
            228755);
        data.add(point10);

        DataPoint point11 = new DataPoint(
            3,
            "mmario",
            "artiseverywhere",
            "US",
            "Art",
            5304959,
            120,
            3700542,
            441,
            117616);
        data.add(point11);

        DataPoint point12 = new DataPoint(
            3,
            "jade",
            "geektechlife",
            "US",
            "Tech",
            9204348,
            201,
            3456702,
            381,
            107240

        );
        data.add(point12);

        DataPoint point13 = new DataPoint(
            6,
            "jade",
            "geektechlife",
            "US",
            "Tech",
            9204348,
            201,
            3456702,
            381,
            107240

        );
        data.add(point13);

        return data;
    }


    private SinglyLinkedList<DataPoint> setupInitialData2()
    {
        SinglyLinkedList<DataPoint> data = new SinglyLinkedList<DataPoint>();

        DataPoint point1 = new DataPoint(
            1,
            "actionDan",
            "wizardHighSchool",
            "US",
            "education",
            53821,
            431,
            95800,
            4129,
            442422);
        data.add(point1);

        DataPoint point2 = new DataPoint(
            1,
            "cryptozoologist",
            "australian_wildlife",
            "",
            "nature",
            15722,
            702,
            1234050,
            156548,
            6744523);
        data.add(point2);

        DataPoint point3 = new DataPoint(
            1,
            "BigGiantCircles",
            "JustBeatz",
            "US",
            "music",
            3065,
            43,
            9203,
            3021,
            46456);
        data.add(point3);

        DataPoint point4 = new DataPoint(
            1,
            "mangledPixel",
            "ArtAllDay",
            "CA",
            "art",
            965039,
            534,
            8131230,
            398583,
            23267961);
        data.add(point4);

        DataPoint point5 = new DataPoint(
            2,
            "actionDan",
            "wizardHighSchool",
            "US",
            "education",
            5864,
            402,
            94300,
            3830,
            608010);
        data.add(point5);

        DataPoint point6 = new DataPoint(
            2,
            "BigGiantCircles",
            "JustBeatz",
            "US",
            "music",
            19165,
            367,
            78023,
            15371,
            454132);
        data.add(point6);

        DataPoint point7 = new DataPoint(
            2,
            "cryptozoologist",
            "australian_wildlife",
            "",
            "nature",
            25624,
            809,
            1456706,
            262398,
            7690402);
        data.add(point7);

        DataPoint point8 = new DataPoint(
            2,
            "mangledPixel",
            "ArtAllDay",
            "CA",
            "art",
            228233,
            96,
            8300936,
            896,
            89310);
        data.add(point8);

        DataPoint point9 = new DataPoint(
            3,
            "actionDan",
            "wizardHighSchool",
            "US",
            "education",
            53282,
            934,
            120343,
            6902,
            802180);
        data.add(point9);

        DataPoint point10 = new DataPoint(
            3,
            "BigGiantCircles",
            "JustBeatz",
            "US",
            "music",
            30065,
            430,
            93203,
            38021,
            416456);
        data.add(point10);

        DataPoint point11 = new DataPoint(
            3,
            "cryptozoologist",
            "australian_wildlife",
            "",
            "nature",
            8549,
            1203,
            1705335,
            120595,
            2565870);
        data.add(point11);

        DataPoint point12 = new DataPoint(
            3,
            "mangledPixel",
            "ArtAllDay",
            "CA",
            "art",
            958175,
            654,
            89413,
            455632,
            42587177);
        data.add(point12);

        return data;
    }
    //

}

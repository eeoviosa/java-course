import java.util.Scanner;

public class Window {
    public static void main(String[] args) {

        // declare variables for height and width
        float height;
        float width;
        float trimCost;
        float glassCost;
        int numOfWindows;

        // declare String variables to hold the user's height and
        //input
        String stringHeight;
        String stringWidth;
        String stringTrimCost;
        String stringGlassCost;
        String stringNumOfWindows;

        // declare other variables
        float areaOfWindow;
        float cost;
        float perimeterOfWindow;

        // declare and initialize the Scanner
        Scanner myScanner = new Scanner(System.in);

        // get input from the user
        System.out.println("Please enter window height:");
        stringHeight = myScanner.nextLine();
        System.out.println("Please enter window width:");
        stringWidth = myScanner.nextLine();
        System.out.println("Please enter number of windows:");
        stringNumOfWindows = myScanner.nextLine();
        System.out.println("Please enter cost of the glass:");
        stringGlassCost = myScanner.nextLine();
        System.out.println("Please enter cost of the trim:");
        stringTrimCost = myScanner.nextLine();

        // convert String values of height and width to float values
        height = Float.parseFloat(stringHeight);
        width = Float.parseFloat(stringWidth);
        trimCost = Float.parseFloat(stringTrimCost);
        glassCost = Float.parseFloat(stringGlassCost);
        numOfWindows = Integer.parseInt(stringNumOfWindows);

        // calculate the area of the window
        areaOfWindow = height * width;

        // calculate the perimeter of the window
        perimeterOfWindow = 2 * (height + width);

        // calculate the total cost - use a hard-coded value
        // for material cost
        cost = ((glassCost * areaOfWindow) + (trimCost * perimeterOfWindow)) * numOfWindows;

        // display the results to the user
        System.out.println("Window height = " + stringHeight);
        System.out.println("Window width = " + stringWidth);
        System.out.println("Window area = " + areaOfWindow);
        System.out.println("Window perimeter = " + perimeterOfWindow);
        System.out.println("Number of Windows = " + numOfWindows);
        System.out.println("Total Cost =  " + cost);
    }
}
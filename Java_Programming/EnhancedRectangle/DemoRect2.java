package Task2;

import java.util.ArrayList;

public class DemoRect2 
{
    public static void main(String[] args) 
    {
        //Create a Rectangle2 object that has length 2 and width 6
        Rectangle2 r1 = new Rectangle2(2,6);


        //Add this object to an ArrayList.
        ArrayList<Rectangle2> RectAL = new ArrayList<>();
        RectAL.add(r1);


        //Insert a second Rectangle2 object into the ArrayList. This object is returned by the first. Rectangle2 object with its dimensions switched. 
        Rectangle2 r2 = r1.dimSwitchedRect(r1);
        RectAL.add(r2);


        //Create a third Rectangle2 object that has length 3 and width 5
        Rectangle2 r3 = new Rectangle2(3,5);
        RectAL.add(r3);
        

        //Print the dimensions of the three objects using the toString method.
        // System.out.println("");
        // for (int i = 0; i < RectAL.size(); i++) {
        //     Rectangle2 r = RectAL.get(i);
        //     System.out.println("The Length of Rectangle " + (i+1) + " is " + r.getLength() + " and the Width of Rectangle " + (i+1) + " is " + r.getWidth());
        // }
        // System.out.println("");

        System.out.println("Dimensions of the three rectangles:");
        for (int i = 0; i < RectAL.size(); i++) {
            Rectangle2 r = RectAL.get(i);
            System.out.println("Rectangle " + (i+1) + ": " + "\n" + r);
            //System.out.println("Rectangle " + (i+1) + ": " + "\n" + r.toString());
            System.out.println("");

        }


        //Compare the third object to the second object using the equals() method and conclude if they are equal in dimensions.
        if (r3.equal(r2))
        {System.out.println("Third Rectangle and Second Rectangle are equal in dimensions.");}
        else
        {System.out.println("Third Rectangle and Second Rectangle are not equal in dimensions.");}
        
        System.out.println("");

        int numRectangles = Rectangle2.NumofRect();
        System.out.println("Number of rectangles created: " + numRectangles);
        
    }
}

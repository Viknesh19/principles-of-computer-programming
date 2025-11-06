package Task2;

public class Rectangle2 {

    private double length;
    private double width;
    private static int numRectangles = 0;

    public Rectangle2(){}
    public Rectangle2(double len, double w){
        length = len; 
        width = w;
        numRectangles++; 
    }
    
    //setter getter
    public void setLength(double len)
    { length = len; }

    public void setWidth(double wid) 
    { width = wid; }
    
    public double getLength()
    { return length; }
    
    public double getWidth()
    { return width; }

    //area
    public double calcArea()
    {return length * width;}

    //method to switch
    public Rectangle2 dimSwitchedRect(Rectangle2 r1)
    {
        return new Rectangle2((int)(r1.getWidth()), (int)(r1.getLength()));
    } 

    //method to equal
    public boolean equal(Rectangle2 r2)
    {
        boolean status;

        // Determine whether this object's symbol and sharePrice fields are equal to object2's symbol and sharePrice fields.
        if ((getWidth() == r2.getWidth()) && (getLength() == r2.getLength()))
            status = true;  // Yes, the objects are equal.
        else
            status = false; // No, the objects are not equal.
      
         // Return the value in status.
        return status;
    }

    public String toString()
    {
        return "The Length of Rectangle is " + getLength() + "\n"+
                "The Width of Rectangle is " + getWidth();
    }

    public static int NumofRect(){
        return numRectangles;
    }
}

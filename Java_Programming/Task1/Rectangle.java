package Task1;

public class Rectangle {
    private double length;
    private double width;

    public Rectangle(){}
    public Rectangle(double len, double w){
        length = len; 
        width = w; 
    }
    
    public void setLength(double len)
    { length = len; }

    public void setWidth(double wid) 
    { width = wid; }
    
    public double getLength()
    { return length; }
    
    public double getWidth()
    { return width; }

    public double calcArea()
    {return length * width;}
}

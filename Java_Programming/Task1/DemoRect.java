package Task1;

import java.util.Scanner;
import java.util.ArrayList;

public class DemoRect 
{
    public static void main(String[] args) 
    {
        Scanner value = new Scanner(System.in);
        
        //Get input
        System.out.println("Reactangle 1");
        int len1, w1;
        System.out.print("Enter the length of the first rectangle : ");
        len1 = value.nextInt();
        System.out.print("Enter the width of the first rectangle : ");
        w1 = value.nextInt();

        System.out.println("");
        System.out.println("Reactangle 2");
        int len2, w2;
        System.out.print("Enter the length of the second rectangle : ");
        len2 = value.nextInt();
        System.out.print("Enter the width of the second rectangle : ");
        w2 = value.nextInt();

        System.out.println("");
        System.out.println("Reactangle 3");
        int len3, w3;
        System.out.print("Enter the length of the third rectangle : ");
        len3 = value.nextInt();
        System.out.print("Enter the width of the third rectangle : ");
        w3 = value.nextInt();

        value.close();
        
        // Object create
        Rectangle r1 = new Rectangle(len1, w1);
        Rectangle r2 = new Rectangle(len2, w2);
        Rectangle r3 = new Rectangle(len3, w3);

        //Array
        ArrayList<Rectangle> arrRect = new ArrayList<>();
        arrRect.add(r1);
        arrRect.add(r2);
        arrRect.add(r3);

        System.out.println("");
        for (int i = 0; i < arrRect.size(); i++) {
            Rectangle r = arrRect.get(i);
            System.out.println("The area of rectangle " + (i+1) + " is " + r.calcArea());
        }
        System.out.println("");

        // public static void printReactangleInfo(rectangle rec){

        //     System.out.print("The area of the first rectangle is " + r1.calcArea());
        //     System.out.print("The area of the second rectangle is " + r2.calcArea());
        //     System.out.print("The area of the third rectangle is " + r3.calcArea());

        // }
    }
}

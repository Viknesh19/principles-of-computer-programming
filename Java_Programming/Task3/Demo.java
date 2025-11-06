package Task3;

public class Demo {
    public static void main(String[] args) {
        
        //create two GradStudent objects for two graduate students.
        GradStudent std1 = new GradStudent("John Doe", "BCS39427", "Raffles", 3.6 );
        GradStudent std2 = new GradStudent("David", "BIT11013", "Sunway", 2.9);

        //print Detail using toString method
        System.out.println("\n");
        System.out.println(std1.toString());
        System.out.println(std2);
        System.out.println();

        //Copy constructor 
        GradStudent std3 = new GradStudent(std1);
        std3.setName("Kenny");
        std3.setID("MPU3223");
        std3.setUgCGPA(3.5);

        System.out.println(std3);
        // Check if std1 and std2 are equal
        if (std1.getPrevUni().equals(std2.getPrevUni())) {
            System.out.println(std1.getName()+ " and " + std2.getName() + " are from same university.");
        } else {
            System.out.println(std1.getName()+ " and " + std2.getName() + " are not from same university.");
        }

        // Check if std1 and std3 are equal
        if (std1.getPrevUni().equals(std3.getPrevUni())) {
            System.out.println(std1.getName()+ " and " + std3.getName() + " are from same university.");
        } 
        else {
            System.out.println(std1.getName()+ " and " + std3.getName() + " are not from same university.");
        }

        // test copy method
        System.out.println();
        Student std4 = std2.copy();
         
        if (std2.equals(std4)) {
            System.out.println("Student 2 (" + std2.getName()+ ") and Student 4 (" + std4.getName() + ") are the same person.");
        } 
        else {
            System.out.println("Student 2 (" + std2.getName()+ ") and Student 4 (" + std4.getName() + ") are not the same person.");
        } 
        System.out.println("std2 equals std4: " + std2.equals(std4));
        System.out.println();

         
    }
}

package Task3;

public class Student {
    
    private String name;
    private String ID;

    //Constructor #1 (no-arg constructor)
    public Student(){
        name = null;
        ID = null;
    }

    //Constructor #2
    public Student(String name, String ID){
        this.name = name; 
        this.ID = ID;
    }

    //Constructor #3 (Copy Constructor)
    public Student(Student obj){
        name = obj.getName();
        ID = obj.getID();
    }
    
    //Setters
    public void setName(String name) { this.name = name; }
    public void setID(String ID) { this.ID = ID; }

    //Getters
    public String getName() { return name; }
    public String getID() { return ID; }

    //toString
    public String toString() 
    {
        String str = this.name+"("+this.ID+")";
        return str;
    }

    //equal
    public boolean equals(Student obj)
    {
        boolean status;

        if ((this.name == obj.name) && (this.ID == obj.ID))
            status = true;
        else
            status = false;

        return status;
    }


    public Student copy()
    {
        Student copyStudent = new Student(name, ID);
        return copyStudent;
    }

    public double calcGPA(String[] grades, int[] credits)
    {
        double GPA = 0.0;
        double points = 0.0;
        int total_credits = 0;

        for (int i = 0; i < grades.length; i++) 
        {
            int credit = credits[i];
            total_credits += credit;

            String grade = grades[i];

            if (grade == "A") 
            { points += 4.0 * credit; } 

            else if (grade == "A-") 
            { points += 3.67 * credit; } 

            else if (grade == "B+") 
            { points += 3.33 * credit; }
            
            else if (grade == "B") 
            { points += 3.0 * credit; }
            
            else if (grade == "B-") 
            { points += 2.67 * credit; }
            
            else if (grade == "C+") 
            { points += 2.33 * credit; }
            
            else if (grade == "C") 
            { points += 2.0 * credit; }
            
            else if (grade == "D") 
            { points += 1.0 * credit; }
             
            else if (grade == "F") 
            { points += 0.0 * credit; }
        }
        
        GPA = points/total_credits;

        return GPA;
    }
}
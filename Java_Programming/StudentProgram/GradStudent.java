package Task3;

public class GradStudent extends Student{
    private String prevUni;
    private double ugCGPA;

    public GradStudent(){
        super();
        prevUni = null;
        ugCGPA = 0.0;
    }

    public GradStudent(String name, String ID, String prevUni, double ugCGPA){
        super(name, ID);
        this.prevUni = prevUni;
        this.ugCGPA = ugCGPA;
    }

    //Copy Consturctor
    public GradStudent(GradStudent obj){
        super(obj.getName(), obj.getID());
        this.prevUni = obj.prevUni;
        this.ugCGPA = obj.ugCGPA;
    }


    public void setPrevUni(String prevUni) {
        this.prevUni = prevUni;
    }

    public void setUgCGPA(double ugCGPA) {
        this.ugCGPA = ugCGPA;
    }

    public String getPrevUni() {
        return prevUni;
    }
    
    public double getUgCGPA() {
        return ugCGPA;
    }

    public double calcGPA(String[] grades, int[] credits)
    {
        double GPA = 0.0;
        double points = 0.0;
        int total_credits = 0;
    
        for (int i = 0; i < grades.length; i++) {
            int credit = credits[i];
            total_credits += credit;
    
            String grade = grades[i];
    
            if (grade == "A") 
            { points += 4.0 * credit; } 

            else if (grade == "B") 
            { points += 3.0 * credit; }

            else if (grade == "C") 
            { points += 2.0 * credit; } 

            else if (grade == "D") 
            { points += 1.0 * credit; } 

            else if (grade == "F") 
            { points += 0.0 * credit; } 
        }
    
        GPA = points / total_credits;
    
        return GPA;
    }
}

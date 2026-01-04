interface Student
{
    void showDetails(); 
}

class CollegeStudent implements Student
{
    String name;
    int roll;
    
    CollegeStudent(String name, int roll)
    {
        this.name = name;
        this.roll = roll;
    }

    @Override
    public void showDetails()
    {
        System.out.println("Name: " + name);
        System.out.println("Roll: " + roll);
    }
}

public class inter
{
    public static void main(String[] args)
    {
        CollegeStudent student1 = new CollegeStudent("Hridoy", 101);
        student1.showDetails();
    }
}

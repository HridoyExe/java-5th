class Student
{
    String name;
    int roll;

    Student(String name, int roll)
    {
        this.name = name;
        this.roll = roll;
    }

    void display() {
        System.out.println("Name: " + name);
        System.out.println("Roll: " + roll);
    }
}

class CollegeStudent extends Student
{
    String department;

    CollegeStudent(String name, int roll, String department)
    {
        super(name, roll);
        this.department = department;
    }

    @Override
    void display()
    {
        super.display(); 
        System.out.println("Department: " + department);
    }
}

public class super_class {
    public static void main(String[] args)
    {
        CollegeStudent student1 = new CollegeStudent("Hridoy", 101, "CSE");
        student1.display();
    }
}

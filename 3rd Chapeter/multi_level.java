class Person
{
    String name;
    Person(String name){
        this.name = name;
    }

    void display() {
        System.out.println("Name: " + name);
    }
}

class Student extends Person
{
    int roll;

    Student(String name, int roll) {
        super(name); 
        this.roll = roll;
    }

    void showRoll()
    {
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

    void showDepartment()
    {
        System.out.println("Department: " + department);
    }
}

public class multi_level
{
    public static void main(String[] args) {
        // Creating an object of CollegeStudent
        CollegeStudent student1 = new CollegeStudent("Hridoy", 101, "CSE");

        student1.display();        // From Person class
        student1.showRoll();       // From Student class
        student1.showDepartment(); // From CollegeStudent class
    }
}

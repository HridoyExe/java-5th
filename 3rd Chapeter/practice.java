class Student
{
    String name;
    int roll;
    Student(String name, int roll)
    {
        this.name = name;
        this.roll = roll;

    }
    void display()
    {
        System.out.println("Name " + name);
        System.out.println("Roll" + roll);
    }
}
class polytechnic extends Student
{
    String department;
    polytechnic(String name, int roll, String department)
    {
        super(name,roll);
        this.department = department;
    }
}
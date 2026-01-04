public class constructor_method
{
    String name;
    int age; 
    constructor_method(String name, int age)
    {
        this.name = name;
        this.age = age; 
    }

    public void display()
    {
        System.out.println(" Name : " + name);
        System.out.println("Age: " + age);
    }
    public static void main(String[] args)
    {
        constructor_method person1 = new constructor_method("Hridoy", 19);
                person1.display();
    }
}

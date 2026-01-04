class copy_constructor {
    String name;
    int rollNumber;
    copy_constructor(String name, int rollNumber) {
        this.name = name;
        this.rollNumber = rollNumber;
    }
    copy_constructor(copy_constructor other) {
        this.name = other.name;
        this.rollNumber = other.rollNumber;
    }
    void display() {
        System.out.println("Name: " + name);
        System.out.println("Roll Number: " + rollNumber);
    }

    public static void main(String[] args) {
        copy_constructor student1 = new copy_constructor("Hridoy", 101);

        copy_constructor student2 = new copy_constructor(student1);
        // System.out.println("Student 1 Details:");
        student1.display();
        // System.out.println("\nStudent 2 Details (Copy of Student 1):");
        student2.display();
    }
}

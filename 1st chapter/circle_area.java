import java.util.Scanner;

class circle_area
{
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Enter the radius: ");
        double r = in.nextDouble();
        
        double area = Math.PI * r * r; 
        System.out.println("Area of Circle -> " + area);
        
        in.close(); 
    }
}

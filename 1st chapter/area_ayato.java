import java.util.Scanner;

public class area_ayato {
    public static void main(String[] args) {
        int l, w, area;
        Scanner s = new Scanner(System.in);
        System.out.println("Enter length rectangle");
        l = s.nextInt();
        System.out.println("Enter your width ");
        w = s.nextInt();
        area = l * w;
        System.out.println("Area of Rectangle->" +area);
        s.close();
    }

}
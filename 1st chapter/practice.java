import java.util.Scanner;
public class practice
{
    public static void main(String[]args)
    {   
        int l,w,area;
        Scanner n = new Scanner(System.in);
        l =n.nextInt();
        w = n.nextInt();
        area = l * w;
        System.out.println(area);
        n.close();
        
    }
}
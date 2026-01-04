import javax.swing.*;
public class parctice
{
    public static void main (String[] args)
    {
        JFrame frame = new JFrame("THis IS BUTTON ");
        JButton button = new JButton("Click");
        button.setBounds(100,100,100,40);
        frame.add(button);

        frame.setSize(333,259);
        frame.setLayout(null);
        frame.setVisible(true);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

    }
   
}


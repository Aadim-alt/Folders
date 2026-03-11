import javax.swing.*;
import java.awt.*;

public class Form extends JFrame
{
    private String[] buttons = {"Add","Edit","Delete","View"};

    public Form()
    {
        setTitle("Layout.java");
        setSize(500,500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        JPanel titlePanel = new JPanel();
        JLabel titleLabel = new JLabel("Welcome to this Page!");

        titlePanel.add(titleLabel);

        JPanel btnPanel = new JPanel();
        btnPanel.setLayout(new FlowLayout());



        JPanel sidePanel = new JPanel();
        sidePanel.setLayout(new BoxLayout(sidePanel, BoxLayout.Y_AXIS));

        for(String btn:buttons){
            JButton button = new JButton(btn);
            button.setMaximumSize(new Dimension(120,40));
            sidePanel.add(button);
        }

        add(titlePanel, BorderLayout.NORTH);
        add(btnPanel, BorderLayout.WEST);
    }

    public static void main(String[] args){
        SwingUtilities.invokeLater(()->
        {
            new Form().setVisible(true);
        });
    }
}

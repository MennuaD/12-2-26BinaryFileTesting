import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class ColorWindow extends JFrame{
    private JLabel messageLabel;
    private JButton greenbutton;
    private JButton orangebutton;
    private JButton greybutton;
    private JPanel panel;
    private final int WINDOW_WIDTH = 200, WINDOW_HEIGHT = 125;

    public ColorWindow(){
        super("Colors");
        setSize(WINDOW_WIDTH, WINDOW_HEIGHT);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        messageLabel = new JLabel("Click a button to select a color.");
        greenbutton = new JButton("Green");
        orangebutton = new JButton("Orange");
        greybutton = new JButton("Grey");
        greenbutton.addActionListener(new GreenButtonListener());
        orangebutton.addActionListener(new OrangeButtonListener());
        greybutton.addActionListener(new GreyButtonListener());
        panel = new JPanel();
        panel.add(messageLabel);
        panel.add(greenbutton);
        panel.add(orangebutton);
        panel.add(greybutton);
        add(panel);
        setVisible(true);
    }

    private class GreenButtonListener implements ActionListener{
        public void actionPerformed(ActionEvent e){
            panel.setBackground(Color.GREEN);
            messageLabel.setForeground(Color.GREEN);
        }
    }

    private class OrangeButtonListener implements ActionListener{
        public void actionPerformed(ActionEvent e){
            panel.setBackground(Color.ORANGE);
            messageLabel.setForeground(Color.ORANGE);
        }
    }

    private class GreyButtonListener implements ActionListener{
        public void actionPerformed(ActionEvent e){
            panel.setBackground(Color.LIGHT_GRAY);
            messageLabel.setForeground(Color.LIGHT_GRAY);
        }
    }

    public static void main(String[] args){
        new ColorWindow();
    }
}
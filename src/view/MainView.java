package view;

import javax.swing.JFrame;


public class MainView
{
    public MainView()
    {
        JFrame frame = new JFrame("Spots");
        frame.setSize(400, 300);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}
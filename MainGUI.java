import javax.swing.*;
import java.awt.*;

public class MainGUI extends JFrame {
    public MainGUI() {
        setTitle("Task Manager");
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        JPanel topBar = new JPanel();
        topBar.add(new JLabel("Task Manager - Core"));
        add(topBar, BorderLayout.NORTH);

        add(new TaskManagerPanel(), BorderLayout.CENTER);
    }

    public static void main(String[] args) {
        new MainGUI().setVisible(true);
    }
}
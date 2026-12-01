import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class TextEditor implements ActionListener {
    private JFrame mainFrame;
    private JLabel headerLabel;
    private JLabel statusLabel;
    private JPanel controlPanel;
    private JMenuItem submit, reset, refine;
    private JTextArea ta;
    private int WIDTH = 800;
    private int HEIGHT = 700;

    public TextEditor() {
        prepareGUI();
    }

    public static void main(String[] args) {
        TextEditor swingControlDemo = new TextEditor();
        //swingControlDemo.showEventDemo();
    }

    private void prepareGUI() {

    }

    private void showEventDemo() {

    }

    @Override
    public void actionPerformed(ActionEvent e) {

    }
}
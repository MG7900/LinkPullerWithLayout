import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class TextEditor implements ActionListener {
    private JFrame mainFrame;
    private JLabel headerLabel;
    private JLabel statusLabel;
    private JPanel controlPanel;
    private JPanel panel;
    private JMenuItem submit, reset, refine;
    private JTextArea ta;
    private int WIDTH = 800;
    private int HEIGHT = 700;
    private JTextArea textArea;

    public TextEditor() {
        prepareGUI();
    }

    public static void main(String[] args) {
        TextEditor swingControlDemo = new TextEditor();
        swingControlDemo.showEventDemo();
    }

    private void prepareGUI() {
        mainFrame = new JFrame("Link Puller");
        mainFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        mainFrame.setSize(WIDTH, HEIGHT);

        textArea = new JTextArea();

        panel = new JPanel();
        panel.setLayout(new BorderLayout());
        panel.add(textArea, BorderLayout.CENTER);

        mainFrame.addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent windowEvent) {
                System.exit(0);
            }
        });

        controlPanel = new JPanel();
        controlPanel.setLayout(new FlowLayout());

        panel.add(controlPanel, BorderLayout.SOUTH);
        panel.add(textArea, BorderLayout.CENTER);
        mainFrame.add(panel);

        mainFrame.setVisible(true);
    }

    private void showEventDemo() {
        //headerLabel.setText("Control in action: Button");

        JButton refineButton = new JButton("Refine");
        JButton submitButton = new JButton("Submit");
        JButton resetButton = new JButton("Reset");

        refineButton.setActionCommand("Refine");
        submitButton.setActionCommand("Submit");
        resetButton.setActionCommand("Reset");

        refineButton.addActionListener(new ButtonClickListener());
        submitButton.addActionListener(new ButtonClickListener());
        resetButton.addActionListener(new ButtonClickListener());

        controlPanel.add(refineButton);
        controlPanel.add(submitButton);
        controlPanel.add(resetButton);

        mainFrame.setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

    }

    private class ButtonClickListener implements ActionListener {
        public void actionPerformed(ActionEvent e) {
            String command = e.getActionCommand();
            if (command.equals("Refine")) {
                statusLabel.setText("Refine Button clicked.");
            }
            if (command.equals("Submit")) {
                statusLabel.setText("Submit Button clicked.");
            }
            if (command.equals("Reset")){
                statusLabel.setText("Reset Button clicked.");
            }
        }
    }
}
import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

//https://docs.oracle.com/javase/8/docs/api/javax/swing/JScrollPane.html used for scroll plane info
public class TextEditor implements ActionListener {
    private JFrame mainFrame;
    private JLabel statusLabel;
    private JLabel headerLabel;
    private JPanel controlPanel;
    private JPanel panel;
    private JPanel bottomPanel;
    private JMenuItem submit, reset, refine;
    private JTextArea ta;
    private int WIDTH = 800;
    private int HEIGHT = 700;
    public JTextArea textArea;
    public JTextField inputArea;
    public String user_link;
    public String user_string;
    public String final_output;
    public String respond_output;
    LinkPuller linkpuller = new LinkPuller();

    public TextEditor() {
        prepareGUI();

    }

    public static void main(String[] args) {
        TextEditor swingControlDemo = new TextEditor();
        swingControlDemo.prepareGUI();
        swingControlDemo.get_Text();
        swingControlDemo.showEventDemo();
    }

    public void get_Text(){
        final_output = linkpuller.link_result;
        System.out.println("hi");
        respond_output = linkpuller.Respond_message;
        System.out.println(respond_output);
        System.out.println(final_output);
    }

    public void prepareGUI() {
        mainFrame = new JFrame("Link Puller");
        mainFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        mainFrame.setSize(WIDTH, HEIGHT);

        textArea = new JTextArea();
        textArea.setEditable(false);
        JScrollPane outputscrollPane = new JScrollPane(textArea);
        outputscrollPane.setHorizontalScrollBarPolicy(ScrollPaneConstants.HORIZONTAL_SCROLLBAR_AS_NEEDED);
        outputscrollPane.setVerticalScrollBarPolicy(ScrollPaneConstants.VERTICAL_SCROLLBAR_AS_NEEDED);

        inputArea = new JTextField(20);
        outputscrollPane.setHorizontalScrollBarPolicy(ScrollPaneConstants.HORIZONTAL_SCROLLBAR_AS_NEEDED);
        outputscrollPane.setVerticalScrollBarPolicy(ScrollPaneConstants.VERTICAL_SCROLLBAR_AS_NEEDED);

        panel = new JPanel();
        panel.setLayout(new BorderLayout());

        headerLabel = new JLabel("Enter New Link: ", JLabel.CENTER);

        controlPanel = new JPanel();
        controlPanel.setLayout(new FlowLayout());
        controlPanel.add(inputArea);

        statusLabel = new JLabel("", JLabel.CENTER);
        statusLabel.setSize(350, 100);

        bottomPanel = new JPanel();
        bottomPanel.setLayout(new BorderLayout());
        bottomPanel.add(controlPanel, BorderLayout.CENTER);
        bottomPanel.add(headerLabel, BorderLayout.NORTH);

        panel.add(bottomPanel, BorderLayout.SOUTH);
        panel.add(outputscrollPane, BorderLayout.CENTER);
        textArea.add(statusLabel);
        mainFrame.add(panel);

        mainFrame.addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent windowEvent) {
                System.exit(0);
            }
        });

        mainFrame.setVisible(true);
    }

    public void showEventDemo() {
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

    //todo: add functions for buttons
    private class ButtonClickListener implements ActionListener {
        public void actionPerformed(ActionEvent e) {
            String command = e.getActionCommand();
            if (command.equals("Submit")) {
                statusLabel.setText("Submit Button clicked.");
                user_link = inputArea.getText();
                linkpuller.htmlRead("", user_link);
                headerLabel.setText("Enter Filter String: ");
            }
            if (command.equals("Refine")) {
                statusLabel.setText("Refine Button clicked.");
                user_string = inputArea.getText();
                linkpuller.htmlRead(user_string, user_link);
            }
            if (command.equals("Reset")){
                statusLabel.setText("Reset Button clicked.");
                textArea.setText("");
                inputArea.setText("");
                headerLabel.setText("Enter new link: ");
            }
        }
    }
}
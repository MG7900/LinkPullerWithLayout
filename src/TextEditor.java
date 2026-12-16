import java.awt.*;
import java.awt.event.*;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.InputStreamReader;
import java.net.URI;
import java.nio.Buffer;
import javax.swing.*;
import java.io.FileReader;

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
    LinkPuller linkpuller = new LinkPuller();
    public String full_link_version;

//    public TextEditor() {
//        prepareGUI();
//
//    }

    public static void main(String[] args) {
        TextEditor swingControlDemo = new TextEditor();
        swingControlDemo.prepareGUI();
        swingControlDemo.showEventDemo();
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
        JButton TurnToFullLinkButton = new JButton("Transform Into Full Link");

        refineButton.setActionCommand("Refine");
        submitButton.setActionCommand("Submit");
        resetButton.setActionCommand("Reset");
        TurnToFullLinkButton.setActionCommand("Transform Into Full Link");

        refineButton.addActionListener(new ButtonClickListener());
        submitButton.addActionListener(new ButtonClickListener());
        resetButton.addActionListener(new ButtonClickListener());
        TurnToFullLinkButton.addActionListener(new ButtonClickListener());

        controlPanel.add(refineButton);
        controlPanel.add(submitButton);
        controlPanel.add(resetButton);
        controlPanel.add(TurnToFullLinkButton);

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
                System.out.println("Submit Button clicked.");
                if(inputArea.getText() == ""){
                    textArea.setText("You haven't inputted a link yet!😭");
                } else {
                    user_link = inputArea.getText();
                    String final_output = linkpuller.htmlRead("", user_link);
                    headerLabel.setText("Enter Filter String: ");
                    textArea.setText(final_output);
                }
            }

            if (command.equals("Refine")) {
                System.out.println("Refine Button clicked.");
                textArea.setText("");
                user_string = inputArea.getText();
                String final_output2 = linkpuller.htmlRead(user_string, user_link);
                System.out.println(final_output2);
                textArea.setText(final_output2);
            }

            if (command.equals("Reset")){
                System.out.println("Reset Button clicked.");
                textArea.setText("");
                inputArea.setText("");
                headerLabel.setText("Enter new link: ");
            }
            if(command.equals("Transform Into Full Link")){
                System.out.println("Transform Into Full Link");
                String input_for_Link_transformation = textArea.getText();
                try(BufferedReader br = new BufferedReader(new FileReader(input_for_Link_transformation))) {
                    for(String new_line = br.readLine(); new_line != null; new_line = br.readLine()){
                        //todo: add appropriate stuff here
                        URI baseURI = URI.create(new_line);
                        URI full_link = baseURI.resolve("");
                    }
                    full_link_version =
                }
                System.out.println("Work Done");
            }
        }
    }
}

//todo: consider making partial links whole again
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
    private int WIDTH = 800;
    private int HEIGHT = 700;
    public JTextArea textArea;      //displays pulled links
    public JTextField inputArea;    //Lets the user type a URL or a filter word
    public String user_link;        //Stores the Website URL
    public String user_string;      //Stores the keyword filter
    LinkPuller linkpuller = new LinkPuller();

    public static void main(String[] args) {
        //the psvm creates the window and sets up the GUI and buttons
        TextEditor swingControlDemo = new TextEditor();
        swingControlDemo.prepareGUI();
        swingControlDemo.showEventDemo();
    }

    public void prepareGUI() {
        //creates the main window and the non editable scroll box
        mainFrame = new JFrame("Link Puller");
        mainFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        mainFrame.setSize(WIDTH, HEIGHT);

        textArea = new JTextArea();
        textArea.setEditable(false);
        JScrollPane outputscrollPane = new JScrollPane(textArea);
        outputscrollPane.setHorizontalScrollBarPolicy(ScrollPaneConstants.HORIZONTAL_SCROLLBAR_AS_NEEDED);
        outputscrollPane.setVerticalScrollBarPolicy(ScrollPaneConstants.VERTICAL_SCROLLBAR_AS_NEEDED);

        //setsup the bottom control panel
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

        //Assembles all the panels into the main frame and displays it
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

        //creates 4 pressable buttons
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

        //adds all buttons to the bottom control bar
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
            //Takes the user_link and outputs the pulled links from that website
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
            //rescans all the pulled links from user_link website and re-displays the link(s) that matches the filter word
            if (command.equals("Refine")) {
                System.out.println("Refine Button clicked.");
                textArea.setText("");
                user_string = inputArea.getText();
                String final_output2 = linkpuller.htmlRead(user_string, user_link);
                System.out.println(final_output2);
                textArea.setText(final_output2);
            }
            // clears both textboxes and resets the inputArea for a new round
            if (command.equals("Reset")){
                System.out.println("Reset Button clicked.");
                textArea.setText("");
                inputArea.setText("");
                headerLabel.setText("Enter new link: ");
            }
            //Loops line-by-line of the links in the TextArea to transform them into full links that can be accessible
            if(command.equals("Transform Into Full Link")){
                //completing the partial links makes every extracted URL standalone, valid, and clickable anywhere
                System.out.println("Transform Into Full Link");

                String full_links_results = "";
                for(String line: textArea.getText().split("\n")){
                    if(!line.isEmpty() && !line.startsWith("http")){
                        if(line.startsWith("//")){
                            line = "https:" + line;
                        } else {
                            line = user_link + line;
                        }
                    }
                    full_links_results += line + "\n";
                }
                //replaces the partial links on the screen with full links
                System.out.println("Work Done");
                textArea.setText("");
                textArea.setText(full_links_results);
            }
        }
    }
}

//todo: consider making partial links whole again
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class SimpleGUIApp extends JFrame{
    private JTextField inputField;
    private JLabel statusLabel;
    private JButton submitButton;
    private JButton clearButton;

    public SimpleGUIApp(){
        setTitle("Java GUI Assignment");
        setSize(400,200);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new FlowLayout(FlowLayout.CENTER,10,20));
        add(new JLabel("Enter your name: "));
        
        inputField = new JTextField(15);
        add(inputField);
        
        submitButton = new JButton("Submit");
        add(submitButton);
        
        clearButton = new JButton("Clear");
        add(clearButton);

        statusLabel = new JLabel("Waiting for user input");
        statusLabel.setForeground(Color.DARK_GRAY);
        add(statusLabel);

        submitButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e){
                String name = inputField.getText();
                if (!name.trim().isEmpty()){
                    statusLabel.setText("Hello, " + name + "! Welcome to Java.");
                    statusLabel.setForeground(Color.RED);
                }
            }
        });
        clearButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e){
                inputField.setText("");
                statusLabel.setText("Form has been reset.");
                statusLabel.setForeground(Color.BLACK);
            }
        });
    }
    public static void main(String[] args){
        SimpleGUIApp app = new SimpleGUIApp();
        app.setLocationRelativeTo(null);
        app.setVisible(true);
    }
}
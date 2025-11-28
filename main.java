import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class PersonForm extends JFrame {

    private JTextField nameField;
    private JTextField ageField;
    private JTextField addressField;
    private JButton submitButton;
    private JTextArea resultArea;

    public PersonForm() {
        setTitle("Person Information");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new GridLayout(5, 2));

        add(new JLabel("Name:"));
        nameField = new JTextField();
        add(nameField);

        add(new JLabel("Age:"));
        ageField = new JTextField();
        add(ageField);

        add(new JLabel("Address:"));
        addressField = new JTextField();
        add(addressField);

        submitButton = new JButton("Submit");
        add(submitButton);

        resultArea = new JTextArea();
        resultArea.setEditable(false);
        add(resultArea);

        submitButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String name = nameField.getText();
                String age = ageField.getText();
                String address = addressField.getText();

                resultArea.setText("Name: " + name + "\n" +
                                   "Age: " + age + "\n" +
                                   "Address: " + address);
            }
        });
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new PersonForm().setVisible(true);
        });
    }
}

import javax.swing.*;
import java.awt.event.*;
import java.io.*;

public class UserForm extends JFrame {

    JTextField firstNameField, lastNameField, addressField, contactField, semesterField;
    JButton saveButton;

    public UserForm() {

        setTitle("User Input Form");
        setSize(500, 400);
        setLayout(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JLabel firstNameLabel = new JLabel("First Name");
        firstNameLabel.setBounds(80, 50, 100, 30);
        add(firstNameLabel);

        firstNameField = new JTextField();
        firstNameField.setBounds(220, 50, 150, 30);
        add(firstNameField);

        JLabel lastNameLabel = new JLabel("Last Name");
        lastNameLabel.setBounds(80, 90, 100, 30);
        add(lastNameLabel);

        lastNameField = new JTextField();
        lastNameField.setBounds(220, 90, 150, 30);
        add(lastNameField);

        JLabel addressLabel = new JLabel("Address");
        addressLabel.setBounds(80, 130, 100, 30);
        add(addressLabel);

        addressField = new JTextField();
        addressField.setBounds(220, 130, 150, 30);
        add(addressField);

        JLabel contactLabel = new JLabel("Contact Number");
        contactLabel.setBounds(80, 170, 120, 30);
        add(contactLabel);

        contactField = new JTextField();
        contactField.setBounds(220, 170, 150, 30);
        add(contactField);

        JLabel semesterLabel = new JLabel("Semester");
        semesterLabel.setBounds(80, 210, 100, 30);
        add(semesterLabel);

        semesterField = new JTextField();
        semesterField.setBounds(220, 210, 150, 30);
        add(semesterField);

        saveButton = new JButton("Save");
        saveButton.setBounds(180, 260, 100, 35);
        add(saveButton);

        saveButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                saveToCSV();
            }
        });

        setVisible(true);
    }

    private void saveToCSV() {

        try {

            File file = new File("student_data.csv");

            if (!file.exists()) {
                file.createNewFile();
            }

            FileWriter writer = new FileWriter(file, true);

            writer.append(firstNameField.getText());
            writer.append(",");
            writer.append(lastNameField.getText());
            writer.append(",");
            writer.append(addressField.getText());
            writer.append(",");
            writer.append(contactField.getText());
            writer.append(",");
            writer.append(semesterField.getText());
            writer.append("\n");

            writer.close();

            JOptionPane.showMessageDialog(this, "Data Saved Successfully!");

        } catch (IOException ex) {
            ex.printStackTrace();
        }
    }

    public static void main(String[] args) {
        new UserForm();
    }
}
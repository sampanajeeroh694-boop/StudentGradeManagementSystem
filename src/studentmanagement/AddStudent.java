
package studentmanagement;

import javax.swing.*;
import java.awt.*;

public class AddStudent extends JFrame {

    public AddStudent() {

        setTitle("Add Student");
        setSize(600, 550);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel(new GridLayout(9, 2, 10, 10));

        panel.setBorder(
            BorderFactory.createEmptyBorder(25, 30, 25, 30)
        );

        // Input Fields
        JTextField idField = new JTextField();
        JTextField firstNameField = new JTextField();
        JTextField lastNameField = new JTextField();

        String[] genders = {"Select Gender", "Male", "Female", "Other"};
        JComboBox<String> genderBox = new JComboBox<>(genders);

        JTextField courseField = new JTextField();

        String[] years = {
            "Select Year Level",
            "1st Year",
            "2nd Year",
            "3rd Year",
            "4th Year"
        };

        JComboBox<String> yearBox = new JComboBox<>(years);

        JTextField contactField = new JTextField();
        JTextField emailField = new JTextField();

        // Add Components
        panel.add(new JLabel("Student ID:"));
        panel.add(idField);

        panel.add(new JLabel("First Name:"));
        panel.add(firstNameField);

        panel.add(new JLabel("Last Name:"));
        panel.add(lastNameField);

        panel.add(new JLabel("Gender:"));
        panel.add(genderBox);

        panel.add(new JLabel("Course/Program:"));
        panel.add(courseField);

        panel.add(new JLabel("Year Level:"));
        panel.add(yearBox);

        panel.add(new JLabel("Contact Number:"));
        panel.add(contactField);

        panel.add(new JLabel("Email Address:"));
        panel.add(emailField);

        JButton saveButton = new JButton("Save Student");

        panel.add(new JLabel(""));
        panel.add(saveButton);

        // Save Student Function
        saveButton.addActionListener(e -> {

            String id = idField.getText().trim();
            String firstName = firstNameField.getText().trim();
            String lastName = lastNameField.getText().trim();
            String gender = (String) genderBox.getSelectedItem();
            String course = courseField.getText().trim();
            String year = (String) yearBox.getSelectedItem();
            String contact = contactField.getText().trim();
            String email = emailField.getText().trim();

            // Validate Empty Fields
            if (id.isEmpty() || firstName.isEmpty()
                    || lastName.isEmpty() || course.isEmpty()
                    || contact.isEmpty() || email.isEmpty()
                    || genderBox.getSelectedIndex() == 0
                    || yearBox.getSelectedIndex() == 0) {

                JOptionPane.showMessageDialog(this,
                    "Please fill in all fields!");

                return;
            }

            // Create Student Object
            Student student = new Student(
                id, firstName, lastName, gender,
                course, year, contact, email
            );

            // Add Student to StudentData
            boolean added = StudentData.addStudent(student);

            
if (added) {

    Dashboard.refreshOpenDashboard();

    JOptionPane.showMessageDialog(this,
        "Student information saved successfully!");

    dispose();

} else {

    JOptionPane.showMessageDialog(this,
        "Student ID already exists!",
        "Duplicate ID",
        JOptionPane.WARNING_MESSAGE);
}

});

add(panel);
}
}
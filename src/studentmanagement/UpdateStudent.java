
package studentmanagement;

import javax.swing.*;
import java.awt.*;

public class UpdateStudent extends JFrame {

    private JTextField idField;
    private JTextField firstNameField;
    private JTextField lastNameField;
    private JTextField courseField;
    private JTextField contactField;
    private JTextField emailField;

    private JComboBox<String> genderBox;
    private JComboBox<String> yearBox;

    public UpdateStudent() {

        setTitle("Update Student");
        setSize(550, 550);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel(new GridLayout(10, 2, 10, 10));

        panel.setBorder(
            BorderFactory.createEmptyBorder(25, 30, 25, 30)
        );

        idField = new JTextField();
        firstNameField = new JTextField();
        lastNameField = new JTextField();
        courseField = new JTextField();
        contactField = new JTextField();
        emailField = new JTextField();

        genderBox = new JComboBox<>(
            new String[]{"Male", "Female", "Other"}
        );

        yearBox = new JComboBox<>(
            new String[]{"1st Year", "2nd Year", "3rd Year", "4th Year"}
        );

        JButton searchButton = new JButton("Load Student");
        JButton updateButton = new JButton("Update Student");

        panel.add(new JLabel("Student ID:"));
        panel.add(idField);

        panel.add(new JLabel("First Name:"));
        panel.add(firstNameField);

        panel.add(new JLabel("Last Name:"));
        panel.add(lastNameField);

        panel.add(new JLabel("Gender:"));
        panel.add(genderBox);

        panel.add(new JLabel("Course:"));
        panel.add(courseField);

        panel.add(new JLabel("Year Level:"));
        panel.add(yearBox);

        panel.add(new JLabel("Contact Number:"));
        panel.add(contactField);

        panel.add(new JLabel("Email Address:"));
        panel.add(emailField);

        panel.add(searchButton);
        panel.add(updateButton);

        add(panel);

        // SEARCH STUDENT
        searchButton.addActionListener(e -> {

            String id = idField.getText().trim();

            Student student = StudentData.searchById(id);

            if (student == null) {

                JOptionPane.showMessageDialog(this,
                    "Student ID not found!");

                return;
            }

            firstNameField.setText(student.getFirstName());
            lastNameField.setText(student.getLastName());
            genderBox.setSelectedItem(student.getGender());
            courseField.setText(student.getCourse());
            yearBox.setSelectedItem(student.getYearLevel());
            contactField.setText(student.getContactNumber());
            emailField.setText(student.getEmail());

            JOptionPane.showMessageDialog(this,
                "Student record loaded successfully!");
        });

        // UPDATE STUDENT
        updateButton.addActionListener(e -> {

            String id = idField.getText().trim();
            String firstName = firstNameField.getText().trim();
            String lastName = lastNameField.getText().trim();
            String gender = (String) genderBox.getSelectedItem();
            String course = courseField.getText().trim();
            String year = (String) yearBox.getSelectedItem();
            String contact = contactField.getText().trim();
            String email = emailField.getText().trim();

            if (id.isEmpty() || firstName.isEmpty()
                    || lastName.isEmpty() || course.isEmpty()
                    || contact.isEmpty() || email.isEmpty()) {

                JOptionPane.showMessageDialog(this,
                    "Please fill in all fields!");

                return;
            }

            Student updatedStudent = new Student(
                id, firstName, lastName, gender,
                course, year, contact, email
            );

            if (StudentData.updateStudent(updatedStudent)) {

                JOptionPane.showMessageDialog(this,
                    "Student updated successfully!");

                dispose();

            } else {

                JOptionPane.showMessageDialog(this,
                    "Student ID not found!");
            }
        });
    }
}

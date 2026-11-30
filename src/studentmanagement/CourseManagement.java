
package studentmanagement;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class CourseManagement extends JFrame {

    private JTextField codeField;
    private JTextField nameField;
    private JTextField instructorField;
    private JTextField unitsField;

    private JTable courseTable;
    private DefaultTableModel model;

    public CourseManagement() {

        setTitle("Course Management");
        setSize(850, 600);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        // TITLE
        JLabel title = new JLabel(
            "COURSE MANAGEMENT",
            SwingConstants.CENTER
        );

        title.setFont(new Font("Arial", Font.BOLD, 24));
        title.setBorder(BorderFactory.createEmptyBorder(15, 10, 15, 10));

        add(title, BorderLayout.NORTH);

        // INPUT PANEL
        JPanel inputPanel = new JPanel(new GridLayout(4, 2, 10, 10));

        inputPanel.setBorder(
            BorderFactory.createEmptyBorder(15, 30, 15, 30)
        );

        codeField = new JTextField();
        nameField = new JTextField();
        instructorField = new JTextField();
        unitsField = new JTextField();

        inputPanel.add(new JLabel("Course Code:"));
        inputPanel.add(codeField);

        inputPanel.add(new JLabel("Course Name:"));
        inputPanel.add(nameField);

        inputPanel.add(new JLabel("Instructor Name:"));
        inputPanel.add(instructorField);

        inputPanel.add(new JLabel("Units:"));
        inputPanel.add(unitsField);

        // BUTTON PANEL
        JButton addButton = new JButton("Add Course");
        JButton updateButton = new JButton("Update Course");
        JButton deleteButton = new JButton("Delete Course");
        JButton clearButton = new JButton("Clear Fields");

        JPanel buttonPanel = new JPanel(new GridLayout(1, 4, 10, 10));

        buttonPanel.add(addButton);
        buttonPanel.add(updateButton);
        buttonPanel.add(deleteButton);
        buttonPanel.add(clearButton);

        // TABLE
        String[] columns = {
            "Course Code",
            "Course Name",
            "Instructor",
            "Units"
        };

        model = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        courseTable = new JTable(model);

        JScrollPane scrollPane = new JScrollPane(courseTable);

        
// TOP PANEL
JPanel topPanel = new JPanel(new BorderLayout());

topPanel.add(title, BorderLayout.NORTH);
topPanel.add(inputPanel, BorderLayout.CENTER);

// MAIN WINDOW
add(topPanel, BorderLayout.NORTH);
add(scrollPane, BorderLayout.CENTER);
add(buttonPanel, BorderLayout.SOUTH);


        // ADD COURSE
        addButton.addActionListener(e -> {

            String code = codeField.getText().trim();
            String name = nameField.getText().trim();
            String instructor = instructorField.getText().trim();
            String unitsText = unitsField.getText().trim();

            if (code.isEmpty() || name.isEmpty()
                    || instructor.isEmpty() || unitsText.isEmpty()) {

                JOptionPane.showMessageDialog(this,
                    "Please fill in all fields!");

                return;
            }

            int units;

            try {
                units = Integer.parseInt(unitsText);

                if (units <= 0) {
                    JOptionPane.showMessageDialog(this,
                        "Units must be greater than zero!");
                    return;
                }

            } catch (NumberFormatException ex) {

                JOptionPane.showMessageDialog(this,
                    "Please enter a valid number for units!");

                return;
            }

            Course course = new Course(
                code, name, instructor, units
            );

            if (CourseData.addCourse(course)) {

                JOptionPane.showMessageDialog(this,
                    "Course added successfully!");

                refreshTable();
                clearFields();

            } else {

                JOptionPane.showMessageDialog(this,
                    "Course code already exists!");
            }
        });

        // SELECT COURSE FROM TABLE
        courseTable.getSelectionModel().addListSelectionListener(e -> {

            if (!e.getValueIsAdjusting()) {

                int row = courseTable.getSelectedRow();

                if (row != -1) {

                    codeField.setText(model.getValueAt(row, 0).toString());
                    nameField.setText(model.getValueAt(row, 1).toString());
                    instructorField.setText(model.getValueAt(row, 2).toString());
                    unitsField.setText(model.getValueAt(row, 3).toString());

                    codeField.setEditable(false);
                }
            }
        });

        // UPDATE COURSE
        updateButton.addActionListener(e -> {

            String code = codeField.getText().trim();
            String name = nameField.getText().trim();
            String instructor = instructorField.getText().trim();
            String unitsText = unitsField.getText().trim();

            if (code.isEmpty() || name.isEmpty()
                    || instructor.isEmpty() || unitsText.isEmpty()) {

                JOptionPane.showMessageDialog(this,
                    "Select a course and complete all fields!");

                return;
            }

            try {

                int units = Integer.parseInt(unitsText);

                if (units <= 0) {
                    JOptionPane.showMessageDialog(this,
                        "Units must be greater than zero!");
                    return;
                }

                Course updatedCourse = new Course(
                    code, name, instructor, units
                );

                if (CourseData.updateCourse(updatedCourse)) {

                    JOptionPane.showMessageDialog(this,
                        "Course updated successfully!");

                    refreshTable();
                    Dashboard.refreshOpenDashboard();
                    clearFields();

                } else {

                    JOptionPane.showMessageDialog(this,
                        "Course not found!");
                }

            } catch (NumberFormatException ex) {

                JOptionPane.showMessageDialog(this,
                    "Please enter a valid number for units!");
            }
        });

        // DELETE COURSE
        deleteButton.addActionListener(e -> {

            String code = codeField.getText().trim();

            if (code.isEmpty()) {
                JOptionPane.showMessageDialog(this,
                    "Please select a course first!");
                return;
            }

            int confirm = JOptionPane.showConfirmDialog(
                this,
                "Delete course " + code + "?",
                "Confirm Delete",
                JOptionPane.YES_NO_OPTION
            );

            if (confirm == JOptionPane.YES_OPTION) {

                
if (CourseData.deleteCourse(code)) {

    JOptionPane.showMessageDialog(this,
        "Course deleted successfully!");

    refreshTable();
    Dashboard.refreshOpenDashboard();
    clearFields();

} else {

    JOptionPane.showMessageDialog(this,
        "Course not found!");
}

            }
        });

        // CLEAR FIELDS
        clearButton.addActionListener(e -> clearFields());

        refreshTable();
    }

    // DISPLAY COURSES
    private void refreshTable() {

        model.setRowCount(0);

        for (Course course : CourseData.getCourses()) {

            model.addRow(new Object[] {
                course.getCourseCode(),
                course.getCourseName(),
                course.getInstructorName(),
                course.getUnits()
            });
        }
    }

    // CLEAR INPUTS
    private void clearFields() {

        codeField.setText("");
        nameField.setText("");
        instructorField.setText("");
        unitsField.setText("");

        codeField.setEditable(true);
        courseTable.clearSelection();
    }
}

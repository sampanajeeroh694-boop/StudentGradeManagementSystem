
package studentmanagement;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class GradeManagement extends JFrame {

    private JTextField studentIdField;
    private JTextField courseCodeField;
    private JTextField prelimField;
    private JTextField midtermField;
    private JTextField finalsField;

    private JTable gradeTable;
    private DefaultTableModel model;

    public GradeManagement() {

        setTitle("Grade Management");
        setSize(950, 600);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        // TITLE
        JLabel title = new JLabel(
            "GRADE MANAGEMENT",
            SwingConstants.CENTER
        );

        title.setFont(new Font("Arial", Font.BOLD, 24));

        // INPUT FIELDS
        JPanel inputPanel = new JPanel(new GridLayout(5, 2, 10, 10));

        inputPanel.setBorder(
            BorderFactory.createEmptyBorder(20, 30, 20, 30)
        );

        studentIdField = new JTextField();
        courseCodeField = new JTextField();
        prelimField = new JTextField();
        midtermField = new JTextField();
        finalsField = new JTextField();

        inputPanel.add(new JLabel("Student ID:"));
        inputPanel.add(studentIdField);

        inputPanel.add(new JLabel("Course Code:"));
        inputPanel.add(courseCodeField);

        inputPanel.add(new JLabel("Prelim Grade:"));
        inputPanel.add(prelimField);

        inputPanel.add(new JLabel("Midterm Grade:"));
        inputPanel.add(midtermField);

        inputPanel.add(new JLabel("Final Grade:"));
        inputPanel.add(finalsField);

        // BUTTONS
        JButton addButton = new JButton("Add Grade");
        JButton deleteButton = new JButton("Delete Grade");
        JButton clearButton = new JButton("Clear Fields");

        JPanel buttonPanel = new JPanel(
            new GridLayout(1, 3, 10, 10)
        );

        buttonPanel.add(addButton);
        buttonPanel.add(deleteButton);
        buttonPanel.add(clearButton);

        // TABLE
        String[] columns = {
            "Student ID",
            "Course Code",
            "Prelim",
            "Midterm",
            "Final",
            "Final Average",
            "Remarks"
        };

        model = new DefaultTableModel(columns, 0) {

            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        gradeTable = new JTable(model);

        JScrollPane scrollPane = new JScrollPane(gradeTable);

        // TOP PANEL
        JPanel topPanel = new JPanel(new BorderLayout());

        topPanel.add(title, BorderLayout.NORTH);
        topPanel.add(inputPanel, BorderLayout.CENTER);

        // MAIN LAYOUT
        add(topPanel, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);

        // ADD GRADE
        addButton.addActionListener(e -> {

            String studentId = studentIdField.getText().trim();
            String courseCode = courseCodeField.getText().trim();

            if (studentId.isEmpty() || courseCode.isEmpty()
                    || prelimField.getText().trim().isEmpty()
                    || midtermField.getText().trim().isEmpty()
                    || finalsField.getText().trim().isEmpty()) {

                JOptionPane.showMessageDialog(this,
                    "Please fill in all fields!");

                return;
            }

            if (StudentData.searchById(studentId) == null) {

                JOptionPane.showMessageDialog(this,
                    "Student ID does not exist!");

                return;
            }

            if (CourseData.searchByCode(courseCode) == null) {

                JOptionPane.showMessageDialog(this,
                    "Course Code does not exist!");

                return;
            }

            try {

                double prelim = Double.parseDouble(
                    prelimField.getText().trim()
                );

                double midterm = Double.parseDouble(
                    midtermField.getText().trim()
                );

                double finals = Double.parseDouble(
                    finalsField.getText().trim()
                );

                if (prelim < 0 || prelim > 100
                        || midterm < 0 || midterm > 100
                        || finals < 0 || finals > 100) {

                    JOptionPane.showMessageDialog(this,
                        "Grades must be between 0 and 100!");

                    return;
                }

                Grade grade = new Grade(
                    studentId, courseCode,
                    prelim, midterm, finals
                );

                if (GradeData.addGrade(grade)) {

                    JOptionPane.showMessageDialog(this,
                        "Grade added successfully!");

                    refreshTable();
                    GradeDashboard.refreshOpenDashboard();
                    Dashboard.refreshOpenDashboard();
                    clearFields();

                } else {

                    JOptionPane.showMessageDialog(this,
                        "This student already has a grade for this course!");
                }

            } catch (NumberFormatException ex) {

                JOptionPane.showMessageDialog(this,
                    "Please enter valid numeric grades!");
            }
        });

        // SELECT GRADE FROM TABLE
        gradeTable.getSelectionModel().addListSelectionListener(e -> {

            if (!e.getValueIsAdjusting()) {

                int row = gradeTable.getSelectedRow();

                if (row != -1) {

                    studentIdField.setText(
                        model.getValueAt(row, 0).toString()
                    );

                    courseCodeField.setText(
                        model.getValueAt(row, 1).toString()
                    );

                    prelimField.setText(
                        model.getValueAt(row, 2).toString()
                    );

                    midtermField.setText(
                        model.getValueAt(row, 3).toString()
                    );

                    finalsField.setText(
                        model.getValueAt(row, 4).toString()
                    );
                }
            }
        });

        // DELETE GRADE
        deleteButton.addActionListener(e -> {

            String studentId = studentIdField.getText().trim();
            String courseCode = courseCodeField.getText().trim();

            if (studentId.isEmpty() || courseCode.isEmpty()) {

                JOptionPane.showMessageDialog(this,
                    "Please select a grade record first!");

                return;
            }

            int confirm = JOptionPane.showConfirmDialog(
                this,
                "Delete this grade record?",
                "Confirm Delete",
                JOptionPane.YES_NO_OPTION
            );

            if (confirm == JOptionPane.YES_OPTION) {

                if (GradeData.deleteGrade(studentId, courseCode)) {

                    JOptionPane.showMessageDialog(this,
                        "Grade deleted successfully!");
refreshTable();
GradeDashboard.refreshOpenDashboard();
Dashboard.refreshOpenDashboard();
clearFields();

                } else {

                    JOptionPane.showMessageDialog(this,
                        "Grade record not found!");
                }
            }
        });

        // CLEAR FIELDS
        clearButton.addActionListener(e -> clearFields());

        refreshTable();
    }

    // REFRESH TABLE
    private void refreshTable() {

        model.setRowCount(0);

        for (Grade grade : GradeData.getGrades()) {

            model.addRow(new Object[] {
                grade.getStudentId(),
                grade.getCourseCode(),
                grade.getPrelim(),
                grade.getMidterm(),
                grade.getFinals(),
                String.format("%.2f", grade.getFinalAverage()),
                grade.getRemarks()
            });
        }
    }

    // CLEAR INPUT FIELDS
    private void clearFields() {

        studentIdField.setText("");
        courseCodeField.setText("");
        prelimField.setText("");
        midtermField.setText("");
        finalsField.setText("");

        gradeTable.clearSelection();
    }
}

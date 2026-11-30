
package studentmanagement;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class Dashboard extends JFrame {
    private static Dashboard openDashboard;

    private JLabel studentCount;
    private JLabel courseCount;
    private JLabel gradeCount;
    private JLabel passedCount;
    private JLabel failedCount;

    public Dashboard() {
        openDashboard = this;

        setTitle("Student Grade Management Dashboard");
        setSize(950, 650);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(15, 15));

        // HEADER
        JLabel title = new JLabel(
            "STUDENT GRADE MANAGEMENT SYSTEM",
            SwingConstants.CENTER
        );

        title.setFont(new Font("Arial", Font.BOLD, 24));
        title.setBorder(BorderFactory.createEmptyBorder(20, 10, 10, 10));

        add(title, BorderLayout.NORTH);

        // SUMMARY CARDS
        JPanel cardsPanel = new JPanel(new GridLayout(1, 5, 10, 10));
        cardsPanel.setBorder(
            BorderFactory.createEmptyBorder(10, 20, 10, 20)
        );

        studentCount = new JLabel("0", SwingConstants.CENTER);
        courseCount = new JLabel("0", SwingConstants.CENTER);
        gradeCount = new JLabel("0", SwingConstants.CENTER);
        passedCount = new JLabel("0", SwingConstants.CENTER);
        failedCount = new JLabel("0", SwingConstants.CENTER);

        cardsPanel.add(createCard("Total Students", studentCount));
        cardsPanel.add(createCard("Total Courses", courseCount));
        cardsPanel.add(createCard("Recorded Grades", gradeCount));
        cardsPanel.add(createCard("Passed", passedCount));
        cardsPanel.add(createCard("Failed", failedCount));

        // MAIN PANEL
        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));

        JLabel menuTitle = new JLabel(
            "STUDENT MANAGEMENT MENU",
            SwingConstants.CENTER
        );

        menuTitle.setFont(new Font("Arial", Font.BOLD, 18));

        JPanel buttonsPanel = new JPanel(
    new GridLayout(4, 2, 15, 15)
);
        buttonsPanel.setBorder(
            BorderFactory.createEmptyBorder(20, 100, 20, 100)
        );

        JButton addButton = new JButton("Add Student");
JButton viewButton = new JButton("View Students");
JButton updateButton = new JButton("Update Student");
JButton deleteButton = new JButton("Delete Student");


JButton gradesButton = new JButton("Manage Grades");
JButton gradeDashboardButton =
        new JButton("Grade Dashboard");

gradeDashboardButton.addActionListener(e -> {
    new GradeDashboard().setVisible(true);
});

gradesButton.addActionListener(e -> {
    new GradeManagement().setVisible(true);
});


JButton logoutButton = new JButton("Logout");
JButton courseButton = new JButton("Course Management");
        buttonsPanel.add(addButton);
buttonsPanel.add(viewButton);
buttonsPanel.add(updateButton);
buttonsPanel.add(deleteButton);
buttonsPanel.add(courseButton);
buttonsPanel.add(gradesButton);
buttonsPanel.add(gradeDashboardButton);
buttonsPanel.add(logoutButton);

        mainPanel.add(menuTitle, BorderLayout.NORTH);
        mainPanel.add(buttonsPanel, BorderLayout.CENTER);

        add(cardsPanel, BorderLayout.CENTER);
        add(mainPanel, BorderLayout.SOUTH);

        // BUTTON ACTIONS

        addButton.addActionListener(e -> {
            new AddStudent().setVisible(true);
            
        });

        viewButton.addActionListener(e -> {
            viewStudents();
        });

        updateButton.addActionListener(e -> {
    new UpdateStudent().setVisible(true);
});

        deleteButton.addActionListener(e -> {
            deleteStudent();
        });

        
       
        courseButton.addActionListener(e -> {
    new CourseManagement().setVisible(true);
});

        logoutButton.addActionListener(e -> {
            dispose();
            new LoginFrame().setVisible(true);
        });

        refreshDashboard();
    }

    // CREATE SUMMARY CARD
    private JPanel createCard(String title, JLabel value) {

        JPanel card = new JPanel(new BorderLayout());

        card.setBorder(
            BorderFactory.createLineBorder(Color.GRAY, 1)
        );

        JLabel label = new JLabel(title, SwingConstants.CENTER);
        label.setFont(new Font("Arial", Font.BOLD, 12));

        value.setFont(new Font("Arial", Font.BOLD, 25));

        card.add(label, BorderLayout.NORTH);
        card.add(value, BorderLayout.CENTER);

        return card;
    }

    // REFRESH DASHBOARD
    // REFRESH DASHBOARD
private void refreshDashboard() {

    // Total Students
    studentCount.setText(
        String.valueOf(StudentData.getStudents().size())
    );

    // Total Courses
    courseCount.setText(
        String.valueOf(CourseData.getCourses().size())
    );

    // Grade Summary
    int totalGrades = 0;
    int passed = 0;
    int failed = 0;

    for (Grade grade : GradeData.getGrades()) {

        totalGrades++;

        if (grade.getRemarks().equalsIgnoreCase("Passed")) {
            passed++;
        } else {
            failed++;
        }
    }

    // Update Dashboard Cards
    gradeCount.setText(String.valueOf(totalGrades));
    passedCount.setText(String.valueOf(passed));
    failedCount.setText(String.valueOf(failed));
}

    // VIEW STUDENTS
    // AUTOMATIC DASHBOARD REFRESH
public static void refreshOpenDashboard() {

    if (openDashboard != null) {
        openDashboard.refreshDashboard();
    }
}
    private void viewStudents() {

        String[] columns = {
            "Student ID",
            "First Name",
            "Last Name",
            "Gender",
            "Course",
            "Year Level",
            "Contact",
            "Email"
        };

        DefaultTableModel model = new DefaultTableModel(columns, 0);

        for (Student student : StudentData.getStudents()) {

            model.addRow(new Object[] {
                student.getId(),
                student.getFirstName(),
                student.getLastName(),
                student.getGender(),
                student.getCourse(),
                student.getYearLevel(),
                student.getContactNumber(),
                student.getEmail()
            });
        }

        JTable table = new JTable(model);

        JScrollPane scrollPane = new JScrollPane(table);

        scrollPane.setPreferredSize(new Dimension(850, 300));

        JOptionPane.showMessageDialog(
            this,
            scrollPane,
            "Student Records",
            JOptionPane.INFORMATION_MESSAGE
        );
    }

    // DELETE STUDENT
    private void deleteStudent() {

        String id = JOptionPane.showInputDialog(
            this,
            "Enter Student ID to delete:"
        );

        if (id == null || id.trim().isEmpty()) {
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(
            this,
            "Are you sure you want to delete Student ID: " + id + "?",
            "Confirm Delete",
            JOptionPane.YES_NO_OPTION
        );

        if (confirm == JOptionPane.YES_OPTION) {

            boolean deleted = StudentData.deleteStudent(id.trim());

            if (deleted) {

                JOptionPane.showMessageDialog(this,
                    "Student deleted successfully!");

                refreshDashboard();

            } else {

                JOptionPane.showMessageDialog(this,
                    "Student ID not found!");
            }
        }
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {
            new Dashboard().setVisible(true);
        });
    }
}

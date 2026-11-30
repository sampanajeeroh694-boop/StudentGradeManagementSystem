
package studentmanagement;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;

public class GradeDashboard extends JFrame {

    private JLabel totalGrades;
    private JLabel passedGrades;
    private JLabel failedGrades;
    private JLabel averageGrade;

    private DefaultTableModel model;

    private static GradeDashboard openDashboard;

    public GradeDashboard() {

        openDashboard = this;

        setTitle("Grade Management Dashboard");
        setSize(1000, 650);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        // HEADER
        JLabel title = new JLabel(
            "GRADE MANAGEMENT DASHBOARD",
            SwingConstants.CENTER
        );

        title.setFont(new Font("Arial", Font.BOLD, 25));
        title.setBorder(
            BorderFactory.createEmptyBorder(20, 10, 20, 10)
        );

        add(title, BorderLayout.NORTH);

        // SUMMARY CARDS
        JPanel cardsPanel = new JPanel(
            new GridLayout(1, 4, 10, 10)
        );

        cardsPanel.setBorder(
            BorderFactory.createEmptyBorder(10, 20, 10, 20)
        );

        totalGrades = new JLabel("0", SwingConstants.CENTER);
        passedGrades = new JLabel("0", SwingConstants.CENTER);
        failedGrades = new JLabel("0", SwingConstants.CENTER);
        averageGrade = new JLabel("0.00", SwingConstants.CENTER);

        cardsPanel.add(createCard("Total Grades", totalGrades));
        cardsPanel.add(createCard("Passed", passedGrades));
        cardsPanel.add(createCard("Failed", failedGrades));
        cardsPanel.add(createCard("Average Grade", averageGrade));

        // GRADE TABLE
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

        JTable table = new JTable(model);
        table.setRowHeight(25);

        JScrollPane scrollPane = new JScrollPane(table);

        JPanel centerPanel = new JPanel(new BorderLayout());

        centerPanel.add(cardsPanel, BorderLayout.NORTH);
        centerPanel.add(scrollPane, BorderLayout.CENTER);

        add(centerPanel, BorderLayout.CENTER);

        // BOTTOM BUTTONS
        JPanel buttonsPanel = new JPanel(new FlowLayout());

        JButton refreshButton = new JButton("Refresh");
        JButton closeButton = new JButton("Close");

        buttonsPanel.add(refreshButton);
        buttonsPanel.add(closeButton);

        add(buttonsPanel, BorderLayout.SOUTH);

        refreshButton.addActionListener(e -> loadGrades());

        closeButton.addActionListener(e -> dispose());

        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosed(WindowEvent e) {
                openDashboard = null;
            }
        });

        loadGrades();
    }

    // SUMMARY CARD
    private JPanel createCard(String title, JLabel value) {

        JPanel card = new JPanel(new BorderLayout());

        card.setBorder(
            BorderFactory.createLineBorder(Color.GRAY)
        );

        JLabel label = new JLabel(
            title, SwingConstants.CENTER
        );

        label.setFont(new Font("Arial", Font.BOLD, 14));
        value.setFont(new Font("Arial", Font.BOLD, 25));

        card.add(label, BorderLayout.NORTH);
        card.add(value, BorderLayout.CENTER);

        return card;
    }

    // LOAD GRADES
    public void loadGrades() {

        model.setRowCount(0);

        int total = 0;
        int passed = 0;
        int failed = 0;
        double sum = 0;

        for (Grade grade : GradeData.getGrades()) {

            double average = grade.getFinalAverage();

            String remarks = grade.getRemarks();

            model.addRow(new Object[] {
                grade.getStudentId(),
                grade.getCourseCode(),
                grade.getPrelim(),
                grade.getMidterm(),
                grade.getFinals(),
                String.format("%.2f", average),
                remarks
            });

            total++;
            sum += average;

            if (remarks.equals("Passed")) {
                passed++;
            } else {
                failed++;
            }
        }

        totalGrades.setText(String.valueOf(total));
        passedGrades.setText(String.valueOf(passed));
        failedGrades.setText(String.valueOf(failed));

        double average = total > 0 ? sum / total : 0;

        averageGrade.setText(String.format("%.2f", average));
    }

    // AUTOMATIC REFRESH
    public static void refreshOpenDashboard() {

        if (openDashboard != null) {
            openDashboard.loadGrades();
        }
    }
}

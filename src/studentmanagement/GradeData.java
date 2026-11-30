
package studentmanagement;

import java.util.ArrayList;

public class GradeData {

    private static ArrayList<Grade> grades =
            new ArrayList<>();

    public static boolean addGrade(Grade grade) {

        for (Grade existing : grades) {

            if (existing.getStudentId().equalsIgnoreCase(
                    grade.getStudentId())
                    && existing.getCourseCode().equalsIgnoreCase(
                    grade.getCourseCode())) {

                return false;
            }
        }

        grades.add(grade);
        return true;
    }

    public static ArrayList<Grade> getGrades() {
        return new ArrayList<>(grades);
    }

    public static Grade searchGrade(
            String studentId, String courseCode) {

        for (Grade grade : grades) {

            if (grade.getStudentId().equalsIgnoreCase(studentId)
                    && grade.getCourseCode().equalsIgnoreCase(courseCode)) {

                return grade;
            }
        }

        return null;
    }

    public static boolean deleteGrade(
            String studentId, String courseCode) {

        Grade grade = searchGrade(studentId, courseCode);

        if (grade != null) {
            grades.remove(grade);
            return true;
        }

        return false;
    }
}

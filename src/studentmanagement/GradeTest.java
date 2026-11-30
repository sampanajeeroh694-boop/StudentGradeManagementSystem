
package studentmanagement;

public class GradeTest {

    public static void main(String[] args) {

        Grade grade = new Grade(
            "2026-001",
            "BSIT",
            70,
            65,
            60
        );

        System.out.println("GRADE COMPUTATION RESULT");
        System.out.println("=========================");
        System.out.println("Student ID: " + grade.getStudentId());
        System.out.println("Course: " + grade.getCourseCode());
        System.out.println("Prelim: " + grade.getPrelim());
        System.out.println("Midterm: " + grade.getMidterm());
        System.out.println("Finals: " + grade.getFinals());

        System.out.println("-------------------------");
        System.out.printf("Final Average: %.2f%n",
            grade.getFinalAverage());

        System.out.println("Remarks: " + grade.getRemarks());
    }
}

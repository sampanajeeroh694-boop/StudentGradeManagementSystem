
package studentmanagement;

public class Grade {

    private String studentId;
    private String courseCode;

    private double prelim;
    private double midterm;
    private double finals;

    public Grade(String studentId, String courseCode,
                 double prelim, double midterm, double finals) {

        this.studentId = studentId;
        this.courseCode = courseCode;
        this.prelim = prelim;
        this.midterm = midterm;
        this.finals = finals;
    }

    public String getStudentId() {
        return studentId;
    }

    public String getCourseCode() {
        return courseCode;
    }

    public double getPrelim() {
        return prelim;
    }

    public double getMidterm() {
        return midterm;
    }

    public double getFinals() {
        return finals;
    }

    public double getFinalAverage() {
        return (prelim * 0.30)
             + (midterm * 0.30)
             + (finals * 0.40);
    }

    public String getRemarks() {
        return getFinalAverage() <= 100
                && getFinalAverage() >= 75
                ? "Passed" : "Failed";
    }
}

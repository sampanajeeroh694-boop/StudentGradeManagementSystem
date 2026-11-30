
package studentmanagement;

public class Course {

    private String courseCode;
    private String courseName;
    private String instructorName;
    private int units;

    public Course(String courseCode, String courseName,
                  String instructorName, int units) {

        this.courseCode = courseCode;
        this.courseName = courseName;
        this.instructorName = instructorName;
        this.units = units;
    }

    public String getCourseCode() {
        return courseCode;
    }

    public String getCourseName() {
        return courseName;
    }

    public String getInstructorName() {
        return instructorName;
    }

    public int getUnits() {
        return units;
    }

    public void setCourseName(String courseName) {
        this.courseName = courseName;
    }

    public void setInstructorName(String instructorName) {
        this.instructorName = instructorName;
    }

    public void setUnits(int units) {
        this.units = units;
    }
}

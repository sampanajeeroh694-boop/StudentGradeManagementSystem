
package studentmanagement;

import java.util.ArrayList;

public class CourseData {

    private static ArrayList<Course> courses =
            new ArrayList<>();

    // Add Course
    public static boolean addCourse(Course course) {

        if (searchByCode(course.getCourseCode()) != null) {
            return false;
        }

        courses.add(course);
        return true;
    }

    // Get All Courses
    public static ArrayList<Course> getCourses() {
        return new ArrayList<>(courses);
    }

    // Search Course by Code
    public static Course searchByCode(String code) {

        for (Course course : courses) {

            if (course.getCourseCode().equalsIgnoreCase(code)) {
                return course;
            }
        }

        return null;
    }

    // Delete Course
    public static boolean deleteCourse(String code) {

        Course course = searchByCode(code);

        if (course != null) {
            courses.remove(course);
            return true;
        }

        return false;
    }

    // Update Course
    public static boolean updateCourse(Course updatedCourse) {

        Course course = searchByCode(
            updatedCourse.getCourseCode()
        );

        if (course == null) {
            return false;
        }

        course.setCourseName(updatedCourse.getCourseName());
        course.setInstructorName(updatedCourse.getInstructorName());
        course.setUnits(updatedCourse.getUnits());

        return true;
    }
}

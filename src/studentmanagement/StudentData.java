

package studentmanagement;

import java.util.ArrayList;

public class StudentData {

    private static ArrayList<Student> students =
            new ArrayList<>();

    // Add Student
    public static boolean addStudent(Student student) {

        if (searchById(student.getId()) != null) {
            return false;
        }

        students.add(student);
        return true;
    }

    // Get All Students
    public static ArrayList<Student> getStudents() {
        return new ArrayList<>(students);
    }

    // Search Student by ID
    public static Student searchById(String id) {

        for (Student student : students) {

            if (student.getId().equalsIgnoreCase(id)) {
                return student;
            }
        }

        return null;
    }

    // Search Student by Name
    public static ArrayList<Student> searchByName(String name) {

        ArrayList<Student> results = new ArrayList<>();

        for (Student student : students) {

            if (student.getName().toLowerCase()
                    .contains(name.toLowerCase())) {

                results.add(student);
            }
        }

        return results;
    }

    // Delete Student
    public static boolean deleteStudent(String id) {

        Student student = searchById(id);

        if (student != null) {
            students.remove(student);
            return true;
        }

        return false;
    }



    // Update Student
    public static boolean updateStudent(Student updatedStudent) {

        Student student = searchById(updatedStudent.getId());

        if (student == null) {
            return false;
        }

        student.setFirstName(updatedStudent.getFirstName());
        student.setLastName(updatedStudent.getLastName());
        student.setGender(updatedStudent.getGender());
        student.setCourse(updatedStudent.getCourse());
        student.setYearLevel(updatedStudent.getYearLevel());
        student.setContactNumber(updatedStudent.getContactNumber());
        student.setEmail(updatedStudent.getEmail());

        return true;
    }
}

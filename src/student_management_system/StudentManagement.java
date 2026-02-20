package student_management_system;

import java.util.ArrayList;

public class StudentManagement {

    private static ArrayList<Student> students = new ArrayList<>();
    private static int totalStudents = 0;

    public static boolean addStudent(int id, String name, int age, String grade) {
        if (getStudentById(id) != null) {
            return false;
        }

        students.add(new Student(id, name, age, grade));
        totalStudents++;
        return true;
    }

    public static boolean updateStudent(int id, String name, int age, String grade) {
        for (Student student : students) {
            if (student.getStudentId() == id) {
                student.setName(name);
                student.setAge(age);
                student.setGrade(grade);
                return true;
            }
        }
        return false;
    }

    public static Student getStudentById(int id) {
        for (Student student : students) {
            if (student.getStudentId() == id) {
                return student;
            }
        }
        return null;
    }

    public static int getTotalStudents() {
        return totalStudents;
    }
}

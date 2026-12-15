
import student.Student;
import course.Course;

public class Main {

    public static void main() {

        Student s = new Student(101, "abc", "CSE");
        Course c = new Course(501, "Java Programming", 4);

        s.displayStudent();
        c.displayCourse();
    }
}
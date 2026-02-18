import java.util.*;

public class StudentService {

    ArrayList<Student> list = new ArrayList<>();

    void addStudent(Student s) {
        list.add(s);
        System.out.println("Student Added");
    }

    void viewStudents() {
        for(Student s : list) {
            s.display();
        }
    }

    void searchStudent(int id) {
        for(Student s : list) {
            if(s.id == id) {
                s.display();
                return;
            }
        }
        System.out.println("Student Not Found");
    }

    void deleteStudent(int id) {
        list.removeIf(s -> s.id == id);
        System.out.println("Student Deleted");
    }
}

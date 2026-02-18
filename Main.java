import java.util.*;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        StudentService service = new StudentService();

        while(true) {
            System.out.println("\n1.Add 2.View 3.Search 4.Delete 5.Exit");
            int choice = sc.nextInt();

            switch(choice) {

                case 1:
                    System.out.println("Enter id name age:");
                    int id = sc.nextInt();
                    String name = sc.next();
                    int age = sc.nextInt();
                    service.addStudent(new Student(id,name,age));
                    break;

                case 2:
                    service.viewStudents();
                    break;

                case 3:
                    System.out.println("Enter id:");
                    service.searchStudent(sc.nextInt());
                    break;

                case 4:
                    System.out.println("Enter id:");
                    service.deleteStudent(sc.nextInt());
                    break;

                case 5:
                    System.exit(0);
            }
        }
    }
}

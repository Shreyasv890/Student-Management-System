import dao.StudentDAO;
import model.Student;
import java.util.List;

public class TestRead {

    public static void main(String[] args) {

        StudentDAO dao = new StudentDAO();
        List<Student> students = dao.getAllStudents();

        System.out.println("---- Student List ----");

        for(Student s : students) {
            System.out.println(
                s.getId() + " | " +
                s.getName() + " | " +
                s.getCourse() + " | " +
                s.getPhone() + " | " +
                s.getEmail()
            );
        }
    }
}

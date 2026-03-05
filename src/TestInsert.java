import dao.StudentDAO;
import model.Student;

public class TestInsert {

    public static void main(String[] args) {

        Student s = new Student(
                "Shreyas",
                "BCA",
                "9876543210",
                "shreyas@gmail.com"
        );

        StudentDAO dao = new StudentDAO();
        dao.insertStudent(s);
    }
}

import dao.StudentDAO;
import model.Student;

public class TestUpdate {

    public static void main(String[] args) {

        Student s = new Student();

        s.setId(1);  // existing ID in database
        s.setName("Shreyas");
        s.setCourse("MCA");
        s.setPhone("9999999999");
        s.setEmail("shreyas_new@gmail.com");

        StudentDAO dao = new StudentDAO();
        dao.updateStudent(s);
    }
}

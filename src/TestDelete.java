import dao.StudentDAO;

public class TestDelete {

    public static void main(String[] args) {

        StudentDAO dao = new StudentDAO();
        dao.deleteStudent(1);  // delete student with id 1
    }
}

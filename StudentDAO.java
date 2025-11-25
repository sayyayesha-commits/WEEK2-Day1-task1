import java.util.ArrayList;

public class StudentDAO {

    ArrayList<children> list = new ArrayList<>();

    public void addStudent(children c) {
        list.add(c);
        System.out.println("Student Added Successfully!");
    }

    public void showStudents() {
        if (list.isEmpty()) {
            System.out.println("No students available.");
            return;
        }

        for (children c : list) {
            System.out.println(c);
        }
    }

    public children searchStudent(int id) {
        for (children c : list) {
            if (c.getId() == id) {
                return c;
            }
        }
        return null;
    }

    public void updateStudent(int id, String newName, String newCourse) {
        children c = searchStudent(id);

        if (c != null) {
            c.setName(newName);
            c.setCourse(newCourse);
            System.out.println("Student Updated!");
        } else {
            System.out.println("Student Not Found.");
        }
    }

    public void deleteStudent(int id) {
        children c = searchStudent(id);

        if (c != null) {
            list.remove(c);
            System.out.println("Student Deleted!");
        } else {
            System.out.println("Student Not Found.");
        }
    }
}

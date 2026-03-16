import java.util.ArrayList;

public class Main {

    public static void main(String[] args) {

        Course course = new Course();

        ArrayList<Student> students = new ArrayList<>();

        students.add(new Student("Ali", course));
        students.add(new Student("Sara", course));
        students.add(new Student("John", course));

        for (Student s : students) {
            s.printDetails();
            System.out.println();
        }

        Statistics.calculateStats(students);
    }
}

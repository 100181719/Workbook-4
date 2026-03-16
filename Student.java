import java.util.Random;

public class Student {

    private String name;
    private int[] marks;
    private Course course;

    public Student(String name, Course course) {

        this.name = name;
        this.course = course;

        marks = new int[4];

        Random random = new Random();

        for (int i = 0; i < marks.length; i++) {
            marks[i] = random.nextInt(101);
        }
    }

    public String getName() {
        return name;
    }

    public int[] getMarks() {
        return marks;
    }

    public void printDetails() {

        System.out.println("Student: " + name);

        for (int i = 0; i < course.getModules().size(); i++) {

            Module module = course.getModules().get(i);
            int mark = marks[i];
            Grade grade = module.convertToGrade(mark);

            System.out.println(
                    module.getModuleName() + " (" + module.getModuleCode() + ") - Mark: "
                            + mark + " Grade: " + grade);
        }
    }
}
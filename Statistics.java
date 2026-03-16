import java.util.ArrayList;

public class Statistics {

    public static void calculateStats(ArrayList<Student> students) {

        int min = 101;
        int max = -1;
        int total = 0;
        int count = 0;

        String minStudent = "";
        String maxStudent = "";

        for (Student student : students) {

            for (int mark : student.getMarks()) {

                if (mark < min) {
                    min = mark;
                    minStudent = student.getName();
                }

                if (mark > max) {
                    max = mark;
                    maxStudent = student.getName();
                }

                total += mark;
                count++;
            }
        }

        double mean = (double) total / count;

        System.out.println("Minimum Mark: " + min + " Student: " + minStudent);
        System.out.println("Maximum Mark: " + max + " Student: " + maxStudent);
        System.out.println("Mean Mark: " + mean);
    }
}
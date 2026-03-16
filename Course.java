import java.util.ArrayList;

public class Course {

    private ArrayList<Module> modules;

    public Course() {

        modules = new ArrayList<>();

        modules.add(new Module("Programming", "CIS101"));
        modules.add(new Module("Networking", "NET102"));
        modules.add(new Module("Cyber Security", "SEC103"));
        modules.add(new Module("Database Systems", "DB104"));
    }

    public ArrayList<Module> getModules() {
        return modules;
    }
}

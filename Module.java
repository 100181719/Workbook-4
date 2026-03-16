public class Module {

    private String moduleName;
    private String moduleCode;

    public Module(String moduleName, String moduleCode) {
        this.moduleName = moduleName;
        this.moduleCode = moduleCode;
    }

    public String getModuleName() {
        return moduleName;
    }

    public String getModuleCode() {
        return moduleCode;
    }

    public Grade convertToGrade(int mark) {

        if (mark >= 70)
            return Grade.A;
        else if (mark >= 60)
            return Grade.B;
        else if (mark >= 50)
            return Grade.C;
        else if (mark >= 40)
            return Grade.D;
        else
            return Grade.F;
    }
}
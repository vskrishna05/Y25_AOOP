// Case Study 3: University Course Registration - Interfaces, Abstract and Sealed Classes
import java.util.*;

public class CourseRegistrationDemo {
    interface Registerable { void register(String studentId); }
    interface Assessable { int calculateGrade(int marks); }
    interface PrerequisiteCheckable { boolean hasPrerequisite(String studentId); }

    static abstract class Course {
        protected final String code;
        protected final String title;
        Course(String code, String title) { this.code = code; this.title = title; }
        String description() { return code + " - " + title; }
    }

    sealed static abstract class UniversityCourse extends Course
            permits RegularCourse, LabCourse, ElectiveCourse, ResearchCourse {
        UniversityCourse(String code, String title) { super(code, title); }
    }

    static final class RegularCourse extends UniversityCourse implements Registerable, Assessable {
        RegularCourse() { super("CS201", "Data Structures"); }
        public void register(String id) { System.out.println(id + " registered for " + code); }
        public int calculateGrade(int marks) { return Math.max(0, Math.min(100, marks)); }
    }
    static final class LabCourse extends UniversityCourse implements Registerable, Assessable {
        LabCourse() { super("CS202L", "Java Lab"); }
        public void register(String id) { System.out.println(id + " registered for " + code); }
        public int calculateGrade(int marks) { return Math.max(0, Math.min(100, marks)); }
    }
    static final class ElectiveCourse extends UniversityCourse implements Registerable, PrerequisiteCheckable {
        ElectiveCourse() { super("CS310", "AI Elective"); }
        public void register(String id) { System.out.println(id + " registered for " + code); }
        public boolean hasPrerequisite(String id) { return id != null && id.startsWith("STU"); }
    }
    static final class ResearchCourse extends UniversityCourse implements PrerequisiteCheckable {
        ResearchCourse() { super("CS490", "Research Project"); }
        public boolean hasPrerequisite(String id) { return id != null && id.startsWith("STU"); }
    }

    public static void main(String[] args) {
        List<UniversityCourse> courses = List.of(
                new RegularCourse(), new LabCourse(), new ElectiveCourse(), new ResearchCourse());
        System.out.println("University course catalogue:");
        for (UniversityCourse c : courses) System.out.println(" - " + c.description());
        Registerable regular = new RegularCourse();
        regular.register("STU1001");
        Assessable lab = new LabCourse();
        System.out.println("Lab marks 86 -> grade " + lab.calculateGrade(86));
        PrerequisiteCheckable elective = new ElectiveCourse();
        System.out.println("STU1001 meets elective prerequisite: " + elective.hasPrerequisite("STU1001"));
        System.out.println("Sealed hierarchy restricts direct course subtypes to the permitted list.");
    }
}

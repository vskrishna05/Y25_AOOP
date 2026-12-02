import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;

@Retention(RetentionPolicy.RUNTIME)
@interface DomainService { }

@DomainService
class MaintenanceService {
    void schedule(String equipment) {
        System.out.println("Maintenance scheduled for " + equipment);
    }
}

interface Facility {
    void show();
}

class Room implements Facility {
    private final String name;
    Room(String name) { this.name = name; }
    public void show() { System.out.println("Room: " + name); }
}

class Ward implements Facility {
    private final String name;
    private final List<Facility> facilities = new ArrayList<>();

    Ward(String name) { this.name = name; }
    void add(Facility facility) { facilities.add(facility); }

    public void show() {
        System.out.println("Ward: " + name);
        for (Facility facility : facilities) facility.show();
    }
}

public class HospitalDemo {
    public static void main(String[] args) throws Exception {
        Ward ward = new Ward("General Ward");
        ward.add(new Room("Room 101"));
        ward.add(new Room("Room 102"));
        ward.show();

        MaintenanceService service = new MaintenanceService();
        service.schedule("Ventilator");

        boolean annotated = false;
        for (Method method : MaintenanceService.class.getDeclaredMethods()) {
            if (method.getName().equals("schedule")) annotated = true;
        }
        if (MaintenanceService.class.isAnnotationPresent(DomainService.class)
                && annotated) {
            System.out.println("Design validation passed: DomainService found");
        } else {
            throw new IllegalStateException("Design validation failed");
        }
    }
}

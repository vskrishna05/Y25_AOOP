import java.util.function.Predicate;
import java.util.function.Consumer;

enum LiftState { IDLE, MOVING, DOOR_OPEN, EMERGENCY }

class Elevator {
    private LiftState state = LiftState.IDLE;

    void requestFloor(int floor) {
        if (state == LiftState.EMERGENCY) {
            System.out.println("Request denied: emergency mode");
            return;
        }
        System.out.println("Moving to floor " + floor);
        state = LiftState.MOVING;
        System.out.println("Elevator state: " + state);
        state = LiftState.DOOR_OPEN;
        System.out.println("Elevator state: " + state);
        state = LiftState.IDLE;
    }

    void emergencyStop() {
        state = LiftState.EMERGENCY;
        System.out.println("Emergency stop activated");
    }
}

interface ElevatorCommand {
    void execute();
}

public class ElevatorDemo {
    public static void main(String[] args) {
        Elevator lift = new Elevator();

        ElevatorCommand floorRequest = () -> lift.requestFloor(5);
        floorRequest.execute();

        Predicate<Integer> validFloor = floor -> floor >= 0 && floor <= 10;
        System.out.println("Floor 8 valid: " + validFloor.test(8));

        Consumer<String> notifier = message ->
                System.out.println("Notification: " + message);
        notifier.accept("Elevator has reached the requested floor.");

        lift.emergencyStop();
        lift.requestFloor(3);
    }
}

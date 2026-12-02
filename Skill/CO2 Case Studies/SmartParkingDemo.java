// Case Study 1: Smart Parking Management System - Design by Contract
import java.util.*;

public class SmartParkingDemo {
    interface SpotAllocator {
        Optional<String> allocate(String vehicleId, String vehicleType);
        int availableCount();
    }

    static class ParkingLot implements SpotAllocator {
        protected final Map<String, String> spots = new LinkedHashMap<>();
        protected final Map<String, String> assignments = new HashMap<>();
        ParkingLot() {
            spots.put("C1", "CAR"); spots.put("C2", "CAR");
            spots.put("B1", "BIKE"); spots.put("E1", "EV");
        }
        public Optional<String> allocate(String id, String type) {
            if (id == null || id.isBlank() || type == null || type.isBlank())
                throw new IllegalArgumentException("Vehicle id/type is required");
            if (assignments.containsKey(id)) return Optional.of(assignments.get(id));
            for (var entry : spots.entrySet()) {
                if (entry.getValue().equalsIgnoreCase(type) && !assignments.containsValue(entry.getKey())) {
                    assignments.put(id, entry.getKey());
                    return Optional.of(entry.getKey());
                }
            }
            return Optional.empty();
        }
        public int availableCount() { return spots.size() - assignments.size(); }
    }

    static class CompactFirstParking extends ParkingLot {
        @Override public Optional<String> allocate(String id, String type) {
            if (id == null || id.isBlank() || type == null || type.isBlank())
                throw new IllegalArgumentException("Vehicle id/type is required");
            if (assignments.containsKey(id)) return Optional.of(assignments.get(id));
            // Same contract; this implementation prioritizes the first compatible spot.
            return super.allocate(id, type);
        }
    }

    static class AccessibleParking extends ParkingLot {
        @Override public Optional<String> allocate(String id, String type) {
            // This lot has the same public rules and data model; it reserves no special
            // category, so it remains substitutable for SpotAllocator.
            return super.allocate(id, type);
        }
    }

    static class SaboteurParking extends ParkingLot {
        @Override public Optional<String> allocate(String id, String type) {
            // Intentional violation: returns a spot without recording it as occupied.
            if (id == null || id.isBlank() || type == null || type.isBlank())
                throw new IllegalArgumentException("Vehicle id/type is required");
            return Optional.of("C1");
        }
    }

    static void contractTest(String label, SpotAllocator allocator) {
        System.out.println("-- " + label + " --");
        Optional<String> first = allocator.allocate("V-101", "CAR");
        Optional<String> second = allocator.allocate("V-102", "CAR");
        System.out.println("First allocation: " + first.orElse("NONE"));
        System.out.println("Second allocation: " + second.orElse("NONE"));
        System.out.println("Available spots: " + allocator.availableCount());
        boolean unique = first.isEmpty() || second.isEmpty() || !first.get().equals(second.get());
        System.out.println("Contract unique-allocation test: " + (unique ? "PASS" : "FAIL"));
    }

    public static void main(String[] args) {
        contractTest("Standard ParkingLot", new ParkingLot());
        contractTest("CompactFirstParking", new CompactFirstParking());
        contractTest("AccessibleParking", new AccessibleParking());
        contractTest("SaboteurParking (expected failure)", new SaboteurParking());
    }
}

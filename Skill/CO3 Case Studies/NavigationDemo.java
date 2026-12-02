interface LocationPort {
    String currentLocation();
}

class MockGpsAdapter implements LocationPort {
    public String currentLocation() {
        return "Central Warehouse";
    }
}

interface RouteRepository {
    void saveRoute(String route);
}

class InMemoryRouteRepository implements RouteRepository {
    public void saveRoute(String route) {
        System.out.println("Route saved: " + route);
    }
}

class RouteService {
    private final LocationPort gps;
    private final RouteRepository repository;

    RouteService(LocationPort gps, RouteRepository repository) {
        this.gps = gps;
        this.repository = repository;
    }

    public void planRoute(String destination) {
        String route = gps.currentLocation() + " -> " + destination;
        System.out.println("Planned route: " + route);
        repository.saveRoute(route);
    }
}

public class NavigationDemo {
    public static void main(String[] args) {
        LocationPort gps = new MockGpsAdapter();
        RouteRepository repository = new InMemoryRouteRepository();
        RouteService service = new RouteService(gps, repository);
        service.planRoute("City Hospital");
    }
}

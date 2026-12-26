
package OOP;

import java.util.ArrayList;
import java.util.List;

enum TrafficLight {
    RED,
    YELLOW,
    GREEN
}

enum CongestionLevel {
    LOW,
    MODERATE,
    HIGH
}

interface TrafficControllable {
    void manageTraffic();
}

abstract class TrafficIntersection {

    private String intersectionName;
    private int northVehicles;
    private int southVehicles;
    private int eastVehicles;
    private int westVehicles;

    public TrafficIntersection(
            String intersectionName,
            int north,
            int south,
            int east,
            int west
    ) {
        if (intersectionName == null || intersectionName.isBlank()) {
            throw new IllegalArgumentException(
                    "Intersection name cannot be empty."
            );
        }

        if (north < 0 || south < 0 || east < 0 || west < 0) {
            throw new IllegalArgumentException(
                    "Vehicle count cannot be negative."
            );
        }

        this.intersectionName = intersectionName;
        this.northVehicles = north;
        this.southVehicles = south;
        this.eastVehicles = east;
        this.westVehicles = west;
    }

    public String getIntersectionName() {
        return intersectionName;
    }

    public int getNorthVehicles() {
        return northVehicles;
    }

    public int getSouthVehicles() {
        return southVehicles;
    }

    public int getEastVehicles() {
        return eastVehicles;
    }

    public int getWestVehicles() {
        return westVehicles;
    }

    public int getTotalVehicles() {
        return northVehicles + southVehicles
                + eastVehicles + westVehicles;
    }

    public CongestionLevel getCongestionLevel() {

        int total = getTotalVehicles();

        if (total >= 100) {
            return CongestionLevel.HIGH;
        } else if (total >= 50) {
            return CongestionLevel.MODERATE;
        }

        return CongestionLevel.LOW;
    }

    public abstract String getIntersectionType();

    public void displayStatus() {
        System.out.println("\nIntersection: " + intersectionName);
        System.out.println("Type: " + getIntersectionType());
        System.out.println("North vehicles: " + northVehicles);
        System.out.println("South vehicles: " + southVehicles);
        System.out.println("East vehicles: " + eastVehicles);
        System.out.println("West vehicles: " + westVehicles);
        System.out.println("Total vehicles: " + getTotalVehicles());
        System.out.println("Congestion: " + getCongestionLevel());
    }
}

class UrbanIntersection extends TrafficIntersection
        implements TrafficControllable {

    private TrafficLight currentSignal = TrafficLight.RED;
    private String prioritizedLane = "None";

    public UrbanIntersection(
            String name,
            int north,
            int south,
            int east,
            int west
    ) {
        super(name, north, south, east, west);
    }

    @Override
    public String getIntersectionType() {
        return "Urban";
    }

    @Override
    public void manageTraffic() {

        int highest = Math.max(
                Math.max(getNorthVehicles(), getSouthVehicles()),
                Math.max(getEastVehicles(), getWestVehicles())
        );

        if (highest == 0) {
            prioritizedLane = "None";
            currentSignal = TrafficLight.RED;
            System.out.println(getIntersectionName()
                    + ": No vehicles detected.");
            return;
        }

        if (highest == getNorthVehicles()) {
            prioritizedLane = "North";
        } else if (highest == getSouthVehicles()) {
            prioritizedLane = "South";
        } else if (highest == getEastVehicles()) {
            prioritizedLane = "East";
        } else {
            prioritizedLane = "West";
        }

        currentSignal = TrafficLight.GREEN;

        System.out.println(getIntersectionName()
                + ": Prioritizing " + prioritizedLane + " lane.");

        System.out.println("Traffic signal: " + currentSignal);
    }
}

class HighwayIntersection extends TrafficIntersection
        implements TrafficControllable {

    private TrafficLight currentSignal = TrafficLight.RED;

    public HighwayIntersection(
            String name,
            int north,
            int south,
            int east,
            int west
    ) {
        super(name, north, south, east, west);
    }

    @Override
    public String getIntersectionType() {
        return "Highway";
    }

    @Override
    public void manageTraffic() {

        int total = getTotalVehicles();

        if (total >= 100) {
            currentSignal = TrafficLight.GREEN;
        } else {
            currentSignal = TrafficLight.RED;
        }

        System.out.println(getIntersectionName()
                + ": Highway traffic signal is "
                + currentSignal);
    }
}

class TrafficManagementCenter {

    private List<TrafficIntersection> intersections =
            new ArrayList<>();

    public void registerIntersection(TrafficIntersection intersection) {

        if (intersection == null) {
            throw new IllegalArgumentException(
                    "Intersection cannot be null."
            );
        }

        intersections.add(intersection);

        System.out.println(intersection.getIntersectionName()
                + " registered successfully.");
    }

    public void displayAllIntersections() {

        for (TrafficIntersection intersection : intersections) {
            intersection.displayStatus();
        }
    }

    public void manageAllTraffic() {

        System.out.println("\n===== TRAFFIC MANAGEMENT =====");

        for (TrafficIntersection intersection : intersections) {

            if (intersection instanceof TrafficControllable controllable) {
                controllable.manageTraffic();
            }
        }
    }
}

public class TrafficManagementDemo {

    public static void main(String[] args) {

        TrafficManagementCenter center =
                new TrafficManagementCenter();

        center.registerIntersection(
                new UrbanIntersection("Downtown", 40, 20, 60, 10)
        );

        center.registerIntersection(
                new HighwayIntersection("Expressway", 30, 40, 20, 15)
        );

        center.registerIntersection(
                new UrbanIntersection("City Center", 10, 15, 5, 0)
        );

        center.displayAllIntersections();

        center.manageAllTraffic();
    }
}

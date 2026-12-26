
package OOP;

import java.util.ArrayList;
import java.util.List;

enum GridStatus {
    NORMAL,
    OVERLOADED
}

interface LoadAdjustable {
    void reducePowerConsumption();
}

abstract class GridBuilding {

    private String buildingName;
    private double powerConsumption;

    public GridBuilding(String buildingName, double powerConsumption) {
        if (buildingName == null || buildingName.isBlank()) {
            throw new IllegalArgumentException("Building name cannot be empty.");
        }

        if (powerConsumption <= 0) {
            throw new IllegalArgumentException("Power consumption must be positive.");
        }

        this.buildingName = buildingName;
        this.powerConsumption = powerConsumption;
    }

    public String getBuildingName() {
        return buildingName;
    }

    public double getPowerConsumption() {
        return powerConsumption;
    }

    protected void setPowerConsumption(double powerConsumption) {
        if (powerConsumption < 0) {
            throw new IllegalArgumentException("Consumption cannot be negative.");
        }

        this.powerConsumption = powerConsumption;
    }

    public abstract String getBuildingType();

    public void displayConsumption() {
        System.out.println(
                buildingName + " (" + getBuildingType() + "): "
                        + getPowerConsumption() + " kW"
        );
    }
}

class ResidentialBuilding extends GridBuilding implements LoadAdjustable {

    public ResidentialBuilding(String name, double consumption) {
        super(name, consumption);
    }

    @Override
    public String getBuildingType() {
        return "Residential";
    }

    @Override
    public void reducePowerConsumption() {
        double reduced = getPowerConsumption() * 0.80;
        setPowerConsumption(reduced);

        System.out.println(getBuildingName()
                + " reduced consumption by 20%.");
    }
}

class CommercialBuilding extends GridBuilding implements LoadAdjustable {

    public CommercialBuilding(String name, double consumption) {
        super(name, consumption);
    }

    @Override
    public String getBuildingType() {
        return "Commercial";
    }

    @Override
    public void reducePowerConsumption() {
        double reduced = getPowerConsumption() * 0.70;
        setPowerConsumption(reduced);

        System.out.println(getBuildingName()
                + " reduced consumption by 30%.");
    }
}

class IndustrialBuilding extends GridBuilding {

    public IndustrialBuilding(String name, double consumption) {
        super(name, consumption);
    }

    @Override
    public String getBuildingType() {
        return "Industrial";
    }
}

class ElectricityGrid {

    private List<GridBuilding> buildings;
    private double maximumCapacity;

    public ElectricityGrid(double maximumCapacity) {
        if (maximumCapacity <= 0) {
            throw new IllegalArgumentException(
                    "Grid capacity must be positive."
            );
        }

        this.maximumCapacity = maximumCapacity;
        this.buildings = new ArrayList<>();
    }

    public void registerBuilding(GridBuilding building) {
        if (building == null) {
            throw new IllegalArgumentException("Building cannot be null.");
        }

        buildings.add(building);

        System.out.println(building.getBuildingName()
                + " registered successfully.");
    }

    public double calculateTotalDemand() {
        double total = 0;

        for (GridBuilding building : buildings) {
            total += building.getPowerConsumption();
        }

        return total;
    }

    public GridStatus checkGridStatus() {
        if (calculateTotalDemand() > maximumCapacity) {
            return GridStatus.OVERLOADED;
        }

        return GridStatus.NORMAL;
    }

    public void manageGridLoad() {

        System.out.println("\nChecking electricity grid...");

        System.out.println("Current demand: "
                + calculateTotalDemand() + " kW");

        if (checkGridStatus() == GridStatus.NORMAL) {
            System.out.println("Grid status: NORMAL");
            return;
        }

        System.out.println("Grid status: OVERLOADED");
        System.out.println("Starting automatic load adjustment...\n");

        for (GridBuilding building : buildings) {

            if (checkGridStatus() == GridStatus.NORMAL) {
                break;
            }

            if (building instanceof LoadAdjustable adjustable) {
                adjustable.reducePowerConsumption();
            }
        }

        System.out.println("\nFinal demand: "
                + calculateTotalDemand() + " kW");

        System.out.println("Final grid status: "
                + checkGridStatus());
    }

    public void displayBuildings() {

        System.out.println("\n===== BUILDING CONSUMPTION =====");

        for (GridBuilding building : buildings) {
            building.displayConsumption();
        }
    }
}

public class ElectricityGridDemo {

    public static void main(String[] args) {

        ElectricityGrid grid = new ElectricityGrid(500);

        grid.registerBuilding(
                new ResidentialBuilding("Residential Area", 150)
        );

        grid.registerBuilding(
                new CommercialBuilding("Shopping Mall", 200)
        );

        grid.registerBuilding(
                new IndustrialBuilding("Factory", 250)
        );

        grid.displayBuildings();

        grid.manageGridLoad();

        grid.displayBuildings();
    }
}

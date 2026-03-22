import java.util.ArrayList;
import java.util.List;

public class Level {
    int floor;
    List<ParkingSpot> spotList;

    public int getFloor() {
        return floor;
    }

    public void setFloor(int floor) {
        this.floor = floor;
    }

    public List<ParkingSpot> getSpotList() {
        return spotList;
    }

    public void setSpotList(List<ParkingSpot> spotList) {
        this.spotList = spotList;
    }

    public Level(int floor) {
        this.floor = floor;
        this.spotList = new ArrayList<>();
    }

    public ParkingSpot getAvailableSpot(VehicleType vehicleType) {
        System.out.println("Your Vehicle is " + vehicleType.name());
        for (ParkingSpot spot: spotList) {
            if (spot.isFree() && spot.spotType.name().equals(vehicleType.name())) {
                return spot;
            }
        }
        return null;
    }

    public ParkingSpot parkVehicle(Vehicle vehicle) {
        ParkingSpot spot = getAvailableSpot(vehicle.vehicleType);
        spot.assignVehicle(vehicle);
        return spot;
    }

    public void addSpot(ParkingSpot spot) {
        this.spotList.add(spot);
    }
}

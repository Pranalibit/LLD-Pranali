import java.util.ArrayList;
import java.util.List;

public class ParkingLot {

    List<Level> levelList;

    public ParkingLot() {
        this.levelList = new ArrayList<>();
    }

    public void addLevel(Level level) {
        levelList.add(level);
    }

    public ParkingSpot findSpot(VehicleType vehicleType) {
        ParkingSpot spot = null;
        for(Level level: levelList) {
            spot = level.getAvailableSpot(vehicleType);
            if (spot != null) return spot;
        }
        throw new RuntimeException("Parking Lot is Full");
    }

    public Ticket parkVehicle(Vehicle vehicle) {
        ParkingSpot spot = findSpot(vehicle.vehicleType);
        spot.assignVehicle(vehicle);
        return new Ticket(spot, vehicle);
    }

    public void unParkVehicle(Ticket ticket) {
        ParkingSpot spot = ticket.getParkingSpot();
        spot.removeVehicle(ticket.getVehicle());
    }

    public void freeSpot(ParkingSpot parkingSpot) {
        parkingSpot.removeVehicle(parkingSpot.getVehicle());
    }
}

public class ParkingSpot{
    Integer spotId;
    SpotType spotType;
    boolean occupied;
    Vehicle vehicle;

    public ParkingSpot(Integer spotId, SpotType spotType) {
        this.spotId = spotId;
        this.spotType = spotType;
        this.occupied = false; // default to false
        this.vehicle = null; //default to bull
    }

    public Integer getSpotId() {
        return spotId;
    }

    public void setSpotId(Integer spotId) {
        this.spotId = spotId;
    }

    public SpotType getSpotType() {
        return spotType;
    }

    public void setSpotType(SpotType spotType) {
        this.spotType = spotType;
    }

    public boolean isOccupied() {
        return occupied;
    }

    public void setOccupied(boolean occupied) {
        this.occupied = occupied;
    }

    public Vehicle getVehicle() {
        return vehicle;
    }

    public void setVehicle(Vehicle vehicle) {
        this.vehicle = vehicle;
    }

    public boolean isFree() {
        return !isOccupied();
    }

    public boolean canFitVehicle(Vehicle vehicle) {
        return spotType.name().equals(vehicle.vehicleType.name()) && isFree();
    }

    public void assignVehicle(Vehicle vehicle) {
        this.occupied = true;
        this.vehicle = vehicle;
    }

    public void removeVehicle(Vehicle vehicle) {
        this.occupied = false;
        this.vehicle = null;
    }
}

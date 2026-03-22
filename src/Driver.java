public class Driver {
    public static void main(String[] args) {
        ParkingLot parkingLot = new ParkingLot();
        Level level = new Level(0);
        level.addSpot(new ParkingSpot(101, SpotType.BIKE));
        level.addSpot(new ParkingSpot(102, SpotType.TRUCK));
        level.addSpot(new ParkingSpot(103, SpotType.CAR));
        parkingLot.addLevel(level);

        // Vehicle Creation
        Vehicle bike = new Bike("MH198080");
        Vehicle car = new Car("MH199090");
        Vehicle truck = new Truck("MH187889");


        System.out.println("==================Parking Vehicle=====================");
        Ticket ticket1 = parkingLot.parkVehicle(bike);
        System.out.println(ticket1);
        Ticket ticket2 = parkingLot.parkVehicle(car);
        System.out.println(ticket2);
        Ticket ticket3 = parkingLot.parkVehicle(truck);
        System.out.println(ticket3);
    }
}

public class ParkingSlot {
    private int slotNumber;
    private VehicleType allowedVehicleType;
    private boolean isOccupied;
    private Vehicle parkedVehicle;

    public ParkingSlot(int slotNumber, VehicleType allowedVehicleType) {
        this.slotNumber = slotNumber;
        this.allowedVehicleType = allowedVehicleType;
        this.isOccupied = false;
        this.parkedVehicle = null;
    }

    public int getSlotNumber() {
        return slotNumber;
    }

    public VehicleType getAllowedVehicleType() {
        return allowedVehicleType;
    }

    public boolean isOccupied() {
        return isOccupied;
    }

    public Vehicle getParkedVehicle() {
        return parkedVehicle;
    }

    public void parkVehicle(Vehicle vehicle) {
        this.parkedVehicle = vehicle;
        this.isOccupied = true;
    }

    public Vehicle unparkVehicle() {
        Vehicle vehicle = this.parkedVehicle;
        this.parkedVehicle = null;
        this.isOccupied = false;
        return vehicle;
    }

    public boolean canPark(VehicleType vehicleType) {
        return !isOccupied && allowedVehicleType == vehicleType;
    }
}

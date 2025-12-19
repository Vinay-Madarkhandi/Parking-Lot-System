public class Vehicle {
    private String vehicleNumber;
    private VehicleType vehicleType;
    private String vehicleColor;

    public Vehicle(VehicleType vehicleType, String vehicleNumber, String vehicleColor) {
        this.vehicleType = vehicleType;
        this.vehicleNumber = vehicleNumber;
        this.vehicleColor = vehicleColor;
    }

    public String getVehicleNumber() {
        return vehicleNumber;
    }

    public VehicleType getVehicleType() {
        return vehicleType;
    }

    public String getVehicleColor() {
        return vehicleColor;
    }
}

import java.util.Scanner;

public class Main {
    private static ParkingLot parkingLot = null;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (sc.hasNextLine()) {
            String line = sc.nextLine().trim();
            if (line.isEmpty()) {
                continue;
            }
            
            String[] parts = line.split("\\s+");
            String command = parts[0];

            try {
                switch (command) {
                    case "create_parking_lot":
                        handleCreateParkingLot(parts);
                        break;
                    case "park_vehicle":
                        handleParkVehicle(parts);
                        break;
                    case "unpark_vehicle":
                        handleUnparkVehicle(parts);
                        break;
                    case "display":
                        handleDisplay(parts);
                        break;
                    case "exit":
                        sc.close();
                        return;
                    default:
                        System.out.println("Invalid command");
                }
            } catch (Exception e) {
                System.out.println("Error processing command: " + e.getMessage());
            }
        }

        sc.close();
    }

    private static void handleCreateParkingLot(String[] parts) {
        if (parts.length != 4) {
            System.out.println("Invalid command format");
            return;
        }

        String parkingLotId = parts[1];
        int numberOfFloors = Integer.parseInt(parts[2]);
        int slotsPerFloor = Integer.parseInt(parts[3]);

        parkingLot = new ParkingLot(parkingLotId, numberOfFloors, slotsPerFloor);
        System.out.println("Created parking lot with " + numberOfFloors + 
                         " floors and " + slotsPerFloor + " slots per floor");
    }

    private static void handleParkVehicle(String[] parts) {
        if (parts.length != 4) {
            System.out.println("Invalid command format");
            return;
        }

        if (parkingLot == null) {
            System.out.println("Parking lot not created");
            return;
        }

        String vehicleTypeStr = parts[1].toUpperCase();
        String regNo = parts[2];
        String color = parts[3];

        VehicleType vehicleType;
        try {
            vehicleType = VehicleType.valueOf(vehicleTypeStr);
        } catch (IllegalArgumentException e) {
            System.out.println("Invalid vehicle type");
            return;
        }

        Vehicle vehicle = new Vehicle(vehicleType, regNo, color);
        Ticket ticket = parkingLot.parkVehicle(vehicle);

        if (ticket == null) {
            System.out.println("Parking Lot Full");
        } else {
            System.out.println("Parked vehicle. Ticket ID: " + ticket.getTicketId());
        }
    }

    private static void handleUnparkVehicle(String[] parts) {
        if (parts.length != 2) {
            System.out.println("Invalid command format");
            return;
        }

        if (parkingLot == null) {
            System.out.println("Parking lot not created");
            return;
        }

        String ticketId = parts[1];
        Vehicle vehicle = parkingLot.unparkVehicle(ticketId);

        if (vehicle == null) {
            System.out.println("Invalid Ticket");
        } else {
            System.out.println("Unparked vehicle with Registration Number: " + 
                             vehicle.getVehicleNumber() + " and Color: " + vehicle.getVehicleColor());
        }
    }

    private static void handleDisplay(String[] parts) {
        if (parts.length != 3) {
            System.out.println("Invalid command format");
            return;
        }

        if (parkingLot == null) {
            System.out.println("Parking lot not created");
            return;
        }

        String displayType = parts[1];
        String vehicleTypeStr = parts[2].toUpperCase();

        VehicleType vehicleType;
        try {
            vehicleType = VehicleType.valueOf(vehicleTypeStr);
        } catch (IllegalArgumentException e) {
            System.out.println("Invalid vehicle type");
            return;
        }

        switch (displayType) {
            case "free_count":
                parkingLot.displayFreeCount(vehicleType);
                break;
            case "free_slots":
                parkingLot.displayFreeSlots(vehicleType);
                break;
            case "occupied_slots":
                parkingLot.displayOccupiedSlots(vehicleType);
                break;
            default:
                System.out.println("Invalid display type");
        }
    }
}
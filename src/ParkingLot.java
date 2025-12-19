import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ParkingLot {
    private String parkingLotId;
    private List<ParkingFloor> floors;
    private Map<String, Ticket> activeTickets;

    public ParkingLot(String parkingLotId, int numberOfFloors, int slotsPerFloor) {
        this.parkingLotId = parkingLotId;
        this.floors = new ArrayList<>();
        this.activeTickets = new HashMap<>();
        
        for (int i = 1; i <= numberOfFloors; i++) {
            floors.add(new ParkingFloor(i, slotsPerFloor));
        }
    }

    public String getParkingLotId() {
        return parkingLotId;
    }

    public int getNumberOfFloors() {
        return floors.size();
    }

    public Ticket parkVehicle(Vehicle vehicle) {
        // Find the first available slot (lowest floor, lowest slot number)
        for (ParkingFloor floor : floors) {
            ParkingSlot slot = floor.findAvailableSlot(vehicle.getVehicleType());
            if (slot != null) {
                slot.parkVehicle(vehicle);
                String ticketId = parkingLotId + "_" + floor.getFloorNumber() + "_" + slot.getSlotNumber();
                Ticket ticket = new Ticket(ticketId, vehicle);
                activeTickets.put(ticketId, ticket);
                return ticket;
            }
        }
        return null; // No available slot
    }

    public Vehicle unparkVehicle(String ticketId) {
        Ticket ticket = activeTickets.get(ticketId);
        if (ticket == null) {
            return null; // Invalid ticket
        }

        // Parse ticket ID to get floor and slot number
        String[] parts = ticketId.split("_");
        if (parts.length != 3) {
            return null;
        }

        try {
            int floorNumber = Integer.parseInt(parts[1]);
            int slotNumber = Integer.parseInt(parts[2]);

            if (floorNumber < 1 || floorNumber > floors.size()) {
                return null;
            }

            ParkingFloor floor = floors.get(floorNumber - 1);
            ParkingSlot slot = floor.getSlot(slotNumber);

            if (slot == null || !slot.isOccupied()) {
                return null;
            }

            Vehicle vehicle = slot.unparkVehicle();
            activeTickets.remove(ticketId);
            return vehicle;
        } catch (NumberFormatException e) {
            return null;
        }
    }

    public void displayFreeCount(VehicleType vehicleType) {
        for (ParkingFloor floor : floors) {
            int freeCount = floor.getFreeCount(vehicleType);
            System.out.println("No. of free slots for " + vehicleType + " on Floor " + 
                             floor.getFloorNumber() + ": " + freeCount);
        }
    }

    public void displayFreeSlots(VehicleType vehicleType) {
        for (ParkingFloor floor : floors) {
            List<Integer> freeSlots = floor.getFreeSlots(vehicleType);
            System.out.print("Free slots for " + vehicleType + " on Floor " + 
                           floor.getFloorNumber() + ": ");
            if (freeSlots.isEmpty()) {
                System.out.println();
            } else {
                for (int i = 0; i < freeSlots.size(); i++) {
                    System.out.print(freeSlots.get(i));
                    if (i < freeSlots.size() - 1) {
                        System.out.print(",");
                    }
                }
                System.out.println();
            }
        }
    }

    public void displayOccupiedSlots(VehicleType vehicleType) {
        for (ParkingFloor floor : floors) {
            List<Integer> occupiedSlots = floor.getOccupiedSlots(vehicleType);
            System.out.print("Occupied slots for " + vehicleType + " on Floor " + 
                           floor.getFloorNumber() + ": ");
            if (occupiedSlots.isEmpty()) {
                System.out.println();
            } else {
                for (int i = 0; i < occupiedSlots.size(); i++) {
                    System.out.print(occupiedSlots.get(i));
                    if (i < occupiedSlots.size() - 1) {
                        System.out.print(",");
                    }
                }
                System.out.println();
            }
        }
    }
}
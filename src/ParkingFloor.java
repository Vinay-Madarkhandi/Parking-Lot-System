import java.util.ArrayList;
import java.util.List;

public class ParkingFloor {
    private int floorNumber;
    private List<ParkingSlot> slots;

    public ParkingFloor(int floorNumber, int numberOfSlots) {
        this.floorNumber = floorNumber;
        this.slots = new ArrayList<>();
        initializeSlots(numberOfSlots);
    }

    private void initializeSlots(int numberOfSlots) {
        // First slot for TRUCK
        if (numberOfSlots >= 1) {
            slots.add(new ParkingSlot(1, VehicleType.TRUCK));
        }
        // Next 2 slots for BIKE
        if (numberOfSlots >= 2) {
            slots.add(new ParkingSlot(2, VehicleType.BIKE));
        }
        if (numberOfSlots >= 3) {
            slots.add(new ParkingSlot(3, VehicleType.BIKE));
        }
        // Remaining slots for CAR
        for (int i = 4; i <= numberOfSlots; i++) {
            slots.add(new ParkingSlot(i, VehicleType.CAR));
        }
    }

    public int getFloorNumber() {
        return floorNumber;
    }

    public ParkingSlot findAvailableSlot(VehicleType vehicleType) {
        for (ParkingSlot slot : slots) {
            if (slot.canPark(vehicleType)) {
                return slot;
            }
        }
        return null;
    }

    public ParkingSlot getSlot(int slotNumber) {
        if (slotNumber < 1 || slotNumber > slots.size()) {
            return null;
        }
        return slots.get(slotNumber - 1);
    }

    public int getFreeCount(VehicleType vehicleType) {
        int count = 0;
        for (ParkingSlot slot : slots) {
            if (slot.getAllowedVehicleType() == vehicleType && !slot.isOccupied()) {
                count++;
            }
        }
        return count;
    }

    public List<Integer> getFreeSlots(VehicleType vehicleType) {
        List<Integer> freeSlots = new ArrayList<>();
        for (ParkingSlot slot : slots) {
            if (slot.getAllowedVehicleType() == vehicleType && !slot.isOccupied()) {
                freeSlots.add(slot.getSlotNumber());
            }
        }
        return freeSlots;
    }

    public List<Integer> getOccupiedSlots(VehicleType vehicleType) {
        List<Integer> occupiedSlots = new ArrayList<>();
        for (ParkingSlot slot : slots) {
            if (slot.getAllowedVehicleType() == vehicleType && slot.isOccupied()) {
                occupiedSlots.add(slot.getSlotNumber());
            }
        }
        return occupiedSlots;
    }
}


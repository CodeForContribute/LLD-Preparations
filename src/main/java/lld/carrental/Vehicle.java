package lld.carrental;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Vehicle {
    private final String id;
    private final String model;
    private final VehicleType type;
    private final List<DateRange> bookedRanges;

    public Vehicle(String id, String model, VehicleType type) {
        this.id = id;
        this.model = model;
        this.type = type;
        this.bookedRanges = new ArrayList<>();
    }

    public boolean isAvailable(LocalDate start, LocalDate end) {
        DateRange requested = new DateRange(start, end);
        return bookedRanges.stream().noneMatch(r -> r.overlaps(requested));
    }

    public void reserve(LocalDate start, LocalDate end) {
        bookedRanges.add(new DateRange(start, end));
    }

    public void release(LocalDate start, LocalDate end) {
        bookedRanges.removeIf(r -> r.start().equals(start) && r.end().equals(end));
    }

    public String getId() { return id; }
    public String getModel() { return model; }
    public VehicleType getType() { return type; }
    public List<DateRange> getBookedRanges() { return bookedRanges; }
}

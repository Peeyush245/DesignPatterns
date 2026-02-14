package model;

import model.enums.SeatType;

public class Seat {
    private final String id;
    private final String label; // e.g., A1
    private final SeatType type;
    private final double price;

    public Seat(String id, String label, SeatType type, double price) {
        this.id = id;
        this.label = label;
        this.type = type;
        this.price = price;
    }

    public String getId() { return id; }
    public String getLabel() { return label; }
    public SeatType getType() { return type; }
    public double getPrice() { return price; }
}

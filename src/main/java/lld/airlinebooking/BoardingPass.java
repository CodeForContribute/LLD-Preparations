package lld.airlinebooking;

/**
 * Immutable boarding pass - built using Builder pattern for complex construction.
 */
public class BoardingPass {
    private final String bookingRef;
    private final String passengerName;
    private final String flightNumber;
    private final String origin;
    private final String destination;
    private final String seatNumber;
    private final SeatClass seatClass;
    private final double price;
    private final String gate;

    private BoardingPass(Builder builder) {
        this.bookingRef = builder.bookingRef;
        this.passengerName = builder.passengerName;
        this.flightNumber = builder.flightNumber;
        this.origin = builder.origin;
        this.destination = builder.destination;
        this.seatNumber = builder.seatNumber;
        this.seatClass = builder.seatClass;
        this.price = builder.price;
        this.gate = builder.gate;
    }

    public void print() {
        System.out.println("╔══════════════════════════════════════╗");
        System.out.println("║        BOARDING PASS                 ║");
        System.out.println("║  Ref: " + pad(bookingRef, 30) + " ║");
        System.out.println("║  Name: " + pad(passengerName, 29) + " ║");
        System.out.println("║  Flight: " + pad(flightNumber, 27) + " ║");
        System.out.println("║  Route: " + pad(origin + " -> " + destination, 28) + " ║");
        System.out.println("║  Seat: " + pad(seatNumber + " (" + seatClass + ")", 29) + " ║");
        System.out.println("║  Gate: " + pad(gate, 29) + " ║");
        System.out.println("║  Price: " + pad("$" + price, 28) + " ║");
        System.out.println("╚══════════════════════════════════════╝");
    }

    private String pad(String s, int len) {
        if (s.length() >= len) return s.substring(0, len);
        return s + " ".repeat(len - s.length());
    }

    public static class Builder {
        private String bookingRef;
        private String passengerName;
        private String flightNumber;
        private String origin;
        private String destination;
        private String seatNumber;
        private SeatClass seatClass;
        private double price;
        private String gate = "TBD";

        public Builder bookingRef(String ref) { this.bookingRef = ref; return this; }
        public Builder passengerName(String name) { this.passengerName = name; return this; }
        public Builder flightNumber(String fn) { this.flightNumber = fn; return this; }
        public Builder origin(String o) { this.origin = o; return this; }
        public Builder destination(String d) { this.destination = d; return this; }
        public Builder seatNumber(String s) { this.seatNumber = s; return this; }
        public Builder seatClass(SeatClass sc) { this.seatClass = sc; return this; }
        public Builder price(double p) { this.price = p; return this; }
        public Builder gate(String g) { this.gate = g; return this; }

        public BoardingPass build() { return new BoardingPass(this); }
    }
}

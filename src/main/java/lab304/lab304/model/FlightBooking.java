package lab304.lab304.model;


import jakarta.persistence.*;

@Entity
public class FlightBooking {
    @Id
    @GeneratedValue (strategy = GenerationType.IDENTITY)
    private Integer bookingId;

    @ManyToOne
    @JoinColumn(name="customer_id", nullable = false)
    private Customer customer;

    @ManyToOne
    @JoinColumn(name = "flight_id", nullable = false)
    private Flight flight;


    public FlightBooking() {
    }

    public FlightBooking(Customer customerId, Flight flightId) {
        this.customer = customerId;
        this.flight = flightId;
    }

    public Integer getBookingId() {
        return bookingId;
    }

    public void setBookingId(Integer bookingId) {
        this.bookingId = bookingId;
    }

    public Customer getCustomerId() {
        return customer;
    }

    public void setCustomerId(Customer customerId) {
        this.customer = customerId;
    }

    public Flight getFlightId() {
        return flight;
    }

    public void setFlightId(Flight flightId) {
        this.flight = flightId;
    }
}

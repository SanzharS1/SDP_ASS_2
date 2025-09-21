package factory_method;

public class Taxi implements Transport {
    @Override
    public void bookTicket() {
        System.out.println("Taxi ticket booked!");
    }
}

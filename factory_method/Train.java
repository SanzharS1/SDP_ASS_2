package factory_method;

public class Train implements Transport {
    @Override
    public void bookTicket() {
        System.out.println("Train ticket booked!");
    }
}

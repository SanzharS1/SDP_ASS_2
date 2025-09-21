package abstract_factory;

public class IntercityTrain implements Transport {
    @Override
    public void bookTicket() {
        System.out.println("Intercity train ticket booked!");
    }
}

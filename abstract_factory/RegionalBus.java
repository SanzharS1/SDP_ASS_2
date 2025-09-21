package abstract_factory;

public class RegionalBus implements Transport {
    @Override
    public void bookTicket() {
        System.out.println("Regional bus ticket booked!");
    }
}


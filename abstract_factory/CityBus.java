package abstract_factory;

public class CityBus implements Transport {
    @Override
    public void bookTicket() {
        System.out.println("City bus ticket booked!");
    }
}

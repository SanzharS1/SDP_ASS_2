package abstract_factory;

public class CityTaxi implements Transport {
    @Override
    public void bookTicket() {
        System.out.println("City taxi ticket booked!");
    }
}

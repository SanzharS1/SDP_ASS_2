package abstract_factory;

public class Main {
    public static void main(String[] args) {
        TransportFactory factory = new CityTransportFactory();

        Transport cityTransport = factory.createCityTransport();
        cityTransport.bookTicket();

        Transport regionalTransport = factory.createRegionalTransport();
        regionalTransport.bookTicket();

        factory = new IntercityTransportFactory();

        cityTransport = factory.createCityTransport();
        cityTransport.bookTicket();

        regionalTransport = factory.createRegionalTransport();
        regionalTransport.bookTicket();
    }
}

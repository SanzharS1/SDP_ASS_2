package factory_method;

public class Main {
    public static void main(String[] args) {
        TransportCreator creator = new BusCreator();
        Transport transport = creator.createTransport();
        transport.bookTicket();

        creator = new TaxiCreator();
        transport = creator.createTransport();
        transport.bookTicket();

        creator = new TrainCreator();
        transport = creator.createTransport();
        transport.bookTicket();
    }
}

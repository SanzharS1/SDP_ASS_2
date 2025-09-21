package factory_method;

public class TaxiCreator extends TransportCreator {
    @Override
    public Transport createTransport() {
        return new Taxi();
    }
}

package factory_method;

public class BusCreator extends TransportCreator {
    @Override
    public Transport createTransport() {
        return new Bus();
    }
}

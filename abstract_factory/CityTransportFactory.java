package abstract_factory;

public class CityTransportFactory implements TransportFactory {
    @Override
    public Transport createCityTransport() {
        return new CityBus();
    }

    @Override
    public Transport createRegionalTransport() {
        return new RegionalBus();
    }
}

package abstract_factory;

public interface TransportFactory {
    Transport createCityTransport();
    Transport createRegionalTransport();
}

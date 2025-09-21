package abstract_factory;

public class IntercityTransportFactory implements TransportFactory {
    @Override
    public Transport createCityTransport() {
        return new CityTaxi();
    }

    @Override
    public Transport createRegionalTransport() {
        return new IntercityTrain();
    }
}

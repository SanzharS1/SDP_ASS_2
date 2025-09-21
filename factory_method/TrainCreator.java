package factory_method;

public class TrainCreator extends TransportCreator {
    @Override
    public Transport createTransport() {
        return new Train();
    }
}

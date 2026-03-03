public class ElectrolyticCapacitorFactory extends CapacitorFactory {

    @Override
    protected Capacitor createCapacitor() {
        return new ElectrolyticCapacitor();
    }
}
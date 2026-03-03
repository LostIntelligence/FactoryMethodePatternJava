public class CeramicCapacitorFactory extends CapacitorFactory {

    @Override
    protected Capacitor createCapacitor() {
        return new CeramicCapacitor();
    }
}
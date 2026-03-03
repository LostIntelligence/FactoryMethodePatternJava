public class TantalumCapacitorFactory extends CapacitorFactory {

    @Override
    protected Capacitor createCapacitor() {
        return new TantalumCapacitor();
    }
}
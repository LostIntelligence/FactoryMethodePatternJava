public abstract class CapacitorFactory {

    protected abstract Capacitor createCapacitor();

    public void restoreCapacitor() {
        Capacitor capacitor = createCapacitor();
        capacitor.restore();
    }
}
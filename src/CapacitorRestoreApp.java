public class CapacitorRestoreApp {

    public static void main(String[] args) {

        CapacitorFactory factory1 = new ElectrolyticCapacitorFactory();
        factory1.restoreCapacitor();

        CapacitorFactory factory2 = new CeramicCapacitorFactory();
        factory2.restoreCapacitor();

        CapacitorFactory factory3 = new TantalumCapacitorFactory();
        factory3.restoreCapacitor();
    }
}
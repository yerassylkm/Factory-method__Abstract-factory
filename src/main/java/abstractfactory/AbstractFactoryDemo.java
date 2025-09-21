package abstractfactory;

public class AbstractFactoryDemo {
    public static void main(String[] args) {
        testFactory(new AppleFactory());
        testFactory(new SamsungFactory());
    }

    private static void testFactory(BrandFactory factory) {
        GadgetStore store = new GadgetStore(factory);
        store.showCatalog();
        System.out.println("----------------");
    }
}

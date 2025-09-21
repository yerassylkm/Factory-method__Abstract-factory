package abstractfactory;

public class GadgetStore {
    private final BrandFactory brandFactory;

    public GadgetStore(BrandFactory brandFactory) {
        this.brandFactory = brandFactory;
    }

    public void showCatalog() {
        Gadget phone = brandFactory.createSmartphone();
        Gadget laptop = brandFactory.createLaptop();

        phone.displayDetails();
        laptop.displayDetails();
    }
}

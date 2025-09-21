package abstractfactory;

public class SamsungFactory implements BrandFactory {
    @Override
    public Gadget createSmartphone() {
        return new GalaxyPhone();
    }

    @Override
    public Gadget createLaptop() {
        return new GalaxyBook();
    }
}

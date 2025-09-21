package abstractfactory;

public class AppleFactory implements BrandFactory {
    @Override
    public Gadget createSmartphone() {
        return new IPhone();
    }

    @Override
    public Gadget createLaptop() {
        return new MacBook();
    }
}

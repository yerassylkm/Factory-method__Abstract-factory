package factorymethod;

public class LaptopFactory implements GadgetFactory {
    @Override
    public Gadget createGadget() {
        return new Laptop();
    }
}

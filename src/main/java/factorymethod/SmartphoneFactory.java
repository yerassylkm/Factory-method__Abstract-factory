package factorymethod;

public class SmartphoneFactory implements GadgetFactory {
    @Override
    public Gadget createGadget() {
        return new Smartphone();
    }
}

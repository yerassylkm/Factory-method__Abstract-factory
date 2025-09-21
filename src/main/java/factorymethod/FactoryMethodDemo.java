package factorymethod;

public class FactoryMethodDemo {
    public static void main(String[] args) {
        GadgetFactory smartphoneFactory = new SmartphoneFactory();
        Gadget smartphone = smartphoneFactory.createGadget();
        smartphone.displayDetails();

        GadgetFactory laptopFactory = new LaptopFactory();
        Gadget laptop = laptopFactory.createGadget();
        laptop.displayDetails();
    }
}

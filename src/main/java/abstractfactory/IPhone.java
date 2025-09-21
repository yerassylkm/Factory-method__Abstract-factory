package abstractfactory;

public class IPhone implements Gadget {
    @Override
    public void displayDetails() {
        System.out.println("Apple iPhone with iOS");
    }
}

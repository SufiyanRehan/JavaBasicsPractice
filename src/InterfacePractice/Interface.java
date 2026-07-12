package InterfacePractice;

@FunctionalInterface
public interface Interface {
    final int a=10;
    void display();


   // void display1();

    default void fuelType(){
        System.out.println("Fuel Type is petrol");
    }

}

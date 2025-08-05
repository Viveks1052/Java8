package Entity;

public class FunctionalInterfaceImpl implements FunctionalInterfaceExample{
    @Override
    public void run() {
        System.out.println("The Interaface is Running");
    }

    @Override
    public void running() {
        System.out.println("This is the second method of Fucntional Interface");
    }



    public static void main(String[] args) {
         FunctionalInterfaceExample Fe = new FunctionalInterfaceImpl();

         Fe.run();
         Fe.running();

    }
}

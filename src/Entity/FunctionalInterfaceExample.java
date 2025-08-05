package Entity;

@FunctionalInterface
public interface FunctionalInterfaceExample {

    void run();

    default void running(){
        System.out.println(" This is the default method in Fucntional Interface");
    }
    static void runningStatic(){
        System.out.println("This is the static method that has to be Run ");
    }

//    void runningStatic();
}

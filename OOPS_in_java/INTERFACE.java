



/*
 Interface is just like a class which contains only abstract method.
 to achieve interface in java by the help of interface / implement keyword
 
 Note:
 
 1. by default variable are public(anywhere we can access)+static(without object we can aceess)+final(value is unchangeble) inside a interface
 2. by default method are public and abstract
 3. from jdk 1.8 onwards interface can have default and static method
 	
 	@override = it is a notation to use a override the methods, (mainly use for abstract method)
 */

interface vehicle
{
    String Name = "TVS";   // public static final
    int Speed = 80;        // public static final

    void start();   // public abstract
    void stop();    // public abstract

    // Default method
    default void colour()
    {
        System.out.println("TVS colour is red");
    }

    // Static method
    static void avg()
    {
        System.out.println("TVS average is 60 kmpl");
    }
}

public class INTERFACE implements vehicle
{
    // Overriding start()
    @Override
    public void start()
    {
        System.out.println("Start(): Insert key and press start button");
    }

    // Overriding stop()
    @Override
    public void stop()
    {
        System.out.println("Stop(): Exit key");
    }

    public static void main(String[] args)
    {
        INTERFACE i = new INTERFACE();

        i.start();
        i.stop();

        System.out.println(Name + " " + Speed);

        i.colour();

        vehicle.avg();
    }
}

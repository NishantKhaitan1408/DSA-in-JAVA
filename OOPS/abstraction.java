public class abstraction {
    public static void main(String[] args) {
        Horse h = new Horse();  //Horse sai pehle Animal(super class) constructor call hoga
        System.out.println(h.color);
        
        Mustang myHorse = new Mustang();
        //Animal ->Horse ->Mustang
    }
}
abstract class Animal{
    String color;
    Animal(){
        System.out.println("animal constructor is called");
    }

    void eat(){
        System.out.println("animal eats");
    }
    abstract void walk();  // Animal just gives idea and no implementation. It is implemented by Horse & Chicken
}

class Horse extends Animal{
    Horse(){
        super();
        System.out.println("horse constructor is called");
    }
    void changeColor(){
        color = "dark brown";
    }
    void walk(){
        System.out.println("walks on 4 legs");
    }
}

class Mustang extends Horse{
    Mustang(){
        System.out.println("mustang constructor is called");
    }
}

class Chicken extends Animal{
    void changeColor(){
        color = "yellow";
    }
    void walk(){
        System.out.println("walks on 2 legs");
    }
}

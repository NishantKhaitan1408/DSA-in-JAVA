public class hello {
    public static void main(String[] args) {
        Vehicle obj1 = new Car();
        obj1.print();
        Vehicle obj2 = new Vehicle();
        obj2.print();
    }
}

class Vehicle{
    void print(){
        System.out.println("Base class");
    }
}
class Car extends Vehicle{
    void print1(){
        System.out.println("Derived class");
    }
}

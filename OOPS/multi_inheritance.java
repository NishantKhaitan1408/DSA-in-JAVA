public class multi_inheritance {
    public static void main(String[] args) {
        Dog dobby = new Dog();
        dobby.eats();
        dobby.legs = 4;
        System.out.println(dobby.legs);

    }
}
class Animal{
    String color;
    void eats(){
        System.out.println("Eats");
    }
    void breathe(){
        System.out.println("Breathes");
    }
}
class Mammal extends Animal{
    int legs;

}
class Dog extends Mammal{
    String breed;
}

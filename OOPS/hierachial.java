public class hierachial{
    public static void main(String[] args) {
        Fish shark = new Fish();
        shark.eat();
        shark.breathe();
    }
}
class Animal{
    String color;
    void eat(){
        System.out.println("eats");
    }
    void breathe(){
        System.out.println("breathes");
    }
}
class Mammal extends Animal{
    void walk(){
        System.out.println("Walks");
    }
}
class Fish extends Animal{
    void swim(){
        System.out.println("Swims in water");
    }
}
class Bird extends Animal{
    void fly(){
        System.out.println("fly");
    }
}
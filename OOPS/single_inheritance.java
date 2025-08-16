public class single_inheritance {
    public static void main(String[] args) {
        Fish shark = new Fish();
        shark.eat();
        shark.breathe();
        shark.swims();
    }
}
//BASE CLASS
class Animal{
    String color;
    void eat(){
        System.out.println("Eats");
    }
    void breathe(){
        System.out.println("Breathes");
    }
}
//DERIVED CLASS
class Fish extends Animal{
    int fins;
    void swims(){
        System.out.println("Swims in water");
    }
}

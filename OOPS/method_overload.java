public class method_overload {
    public static void main(String[] args) {
        Calcualtor calc = new Calcualtor();
        System.out.println(calc.sum(1,2));
        System.out.println(calc.sum(1.5f, 2.5f));
        System.out.println(calc.sum(1,2,3));
    }
}
class Calcualtor{
    int sum(int a, int b){
        return a+b;
    }
    float sum(float a, float b){
        return a+b;
    }
    int sum(int a, int b, int c){
        return a+b+c;
    }
}

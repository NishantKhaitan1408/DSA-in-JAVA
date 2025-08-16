class Complex{
    float real,img;
    Complex(){
        real = 0.0f;
        img = 0.0f;
    }
    Complex(float a , float b){
        real = a;
        img = b;
    }
    void show(){
        System.out.println(real + "+ i"+img);
    }
    Complex add(Complex p){
        Complex c = new Complex();
        c.real = real + p.real;
        c.img = img + p.img;
        return c;
    }
}

public class Complex_Demo {
    public static void main(String[] args) {
        Complex c1 = new Complex(1,2);
        Complex c2 = new Complex(3,4);
        Complex t = c1.add(c2);
        t.show();
    }
}
